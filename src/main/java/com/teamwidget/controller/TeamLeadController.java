package com.teamwidget.controller;

import com.teamwidget.model.RequestStatus;
import com.teamwidget.model.ApplicationStatus;
import com.teamwidget.model.TeamRequest;
import com.teamwidget.service.CandidateApplicationService;
import com.teamwidget.service.TeamLeadAccessService;
import com.teamwidget.service.TeamRequestService;
import com.teamwidget.web.AccessKeyForm;
import com.teamwidget.web.TeamRequestForm;
import jakarta.servlet.http.HttpSession;
import jakarta.validation.Valid;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;

@Controller
@RequestMapping("/lead")
public class TeamLeadController {

    private final TeamLeadAccessService teamLeadAccessService;
    private final TeamRequestService teamRequestService;
    private final CandidateApplicationService candidateApplicationService;

    public TeamLeadController(
            TeamLeadAccessService teamLeadAccessService,
            TeamRequestService teamRequestService,
            CandidateApplicationService candidateApplicationService
    ) {
        this.teamLeadAccessService = teamLeadAccessService;
        this.teamRequestService = teamRequestService;
        this.candidateApplicationService = candidateApplicationService;
    }

    @GetMapping("/requests/{slug}/login")
    public String loginPage(@PathVariable String slug, @RequestParam(name = "next", required = false) String next, Model model) {
        TeamRequest teamRequest = teamRequestService.getBySlug(slug);
        AccessKeyForm accessKeyForm = new AccessKeyForm();
        accessKeyForm.setNextPath(defaultNextPath(slug, next));
        model.addAttribute("teamRequest", teamRequest);
        model.addAttribute("accessKeyForm", accessKeyForm);
        return "teamlead-login";
    }

    @PostMapping("/requests/{slug}/login")
    public String login(
            @PathVariable String slug,
            @Valid @ModelAttribute("accessKeyForm") AccessKeyForm accessKeyForm,
            BindingResult bindingResult,
            HttpSession session,
            Model model
    ) {
        TeamRequest teamRequest = teamRequestService.getBySlug(slug);
        if (bindingResult.hasErrors()) {
            accessKeyForm.setNextPath(defaultNextPath(slug, accessKeyForm.getNextPath()));
            model.addAttribute("teamRequest", teamRequest);
            return "teamlead-login";
        }

        boolean authorized = teamLeadAccessService.authorize(teamRequest, accessKeyForm.getAccessKey(), session);
        if (!authorized) {
            accessKeyForm.setNextPath(defaultNextPath(slug, accessKeyForm.getNextPath()));
            model.addAttribute("teamRequest", teamRequest);
            model.addAttribute("authError", "Ключ доступа не подходит для этого виджета. Проверьте API-ключ, который выдал администратор сайта.");
            return "teamlead-login";
        }

        return "redirect:" + defaultNextPath(slug, accessKeyForm.getNextPath());
    }

    @GetMapping("/requests/{slug}")
    public String dashboard(
            @PathVariable String slug,
            @ModelAttribute("requestForm") TeamRequestForm requestForm,
            HttpSession session,
            Model model
    ) {
        TeamRequest teamRequest = teamRequestService.getBySlug(slug);
        if (!teamLeadAccessService.isAuthorized(teamRequest, session)) {
            return "redirect:/lead/requests/" + slug + "/login?next=/lead/requests/" + slug;
        }

        if (requestForm.isEmpty()) {
            teamRequestService.fillForm(teamRequest, requestForm);
        }

        populateDashboardModel(model, teamRequest);
        return "teamlead-dashboard";
    }

    @PostMapping("/requests/{slug}")
    public String updateRequest(
            @PathVariable String slug,
            @Valid @ModelAttribute("requestForm") TeamRequestForm requestForm,
            BindingResult bindingResult,
            HttpSession session,
            Model model,
            RedirectAttributes redirectAttributes
    ) {
        TeamRequest teamRequest = teamRequestService.getBySlug(slug);
        if (!teamLeadAccessService.isAuthorized(teamRequest, session)) {
            return "redirect:/lead/requests/" + slug + "/login?next=/lead/requests/" + slug;
        }

        validateExperienceOptions(requestForm, bindingResult);
        if (bindingResult.hasErrors()) {
            populateDashboardModel(model, teamRequest);
            return "teamlead-dashboard";
        }

        teamRequestService.update(teamRequest, requestForm);
        redirectAttributes.addFlashAttribute("successMessage", "Запрос обновлён. Embedded-виджет уже показывает новые данные на странице сайта.");
        return "redirect:/lead/requests/" + slug;
    }

    @PostMapping("/requests/{slug}/logout")
    public String logout(@PathVariable String slug, HttpSession session) {
        TeamRequest teamRequest = teamRequestService.getBySlug(slug);
        teamLeadAccessService.logout(teamRequest, session);
        return "redirect:" + teamRequest.getEmbedPagePath();
    }

    @PostMapping("/requests/{slug}/applications/{applicationId}/status")
    public String updateApplicationStatus(
            @PathVariable String slug,
            @PathVariable Long applicationId,
            @RequestParam ApplicationStatus status,
            HttpSession session,
            RedirectAttributes redirectAttributes
    ) {
        TeamRequest teamRequest = teamRequestService.getBySlug(slug);
        if (!teamLeadAccessService.isAuthorized(teamRequest, session)) {
            return "redirect:/lead/requests/" + slug + "/login?next=/lead/requests/" + slug;
        }

        candidateApplicationService.updateStatus(teamRequest, applicationId, status);
        redirectAttributes.addFlashAttribute("successMessage", "Статус заявки обновлён.");
        return "redirect:/lead/requests/" + slug;
    }

    @PostMapping("/requests/{slug}/applications/{applicationId}/delete")
    public String deleteApplication(
            @PathVariable String slug,
            @PathVariable Long applicationId,
            HttpSession session,
            RedirectAttributes redirectAttributes
    ) {
        TeamRequest teamRequest = teamRequestService.getBySlug(slug);
        if (!teamLeadAccessService.isAuthorized(teamRequest, session)) {
            return "redirect:/lead/requests/" + slug + "/login?next=/lead/requests/" + slug;
        }

        candidateApplicationService.deleteApplication(teamRequest, applicationId);
        redirectAttributes.addFlashAttribute("successMessage", "Заявка удалена из входящих.");
        return "redirect:/lead/requests/" + slug;
    }

    private void populateDashboardModel(Model model, TeamRequest teamRequest) {
        model.addAttribute("teamRequest", teamRequest);
        model.addAttribute("applications", candidateApplicationService.findApplications(teamRequest));
        model.addAttribute("statuses", RequestStatus.values());
    }

    private void validateExperienceOptions(TeamRequestForm requestForm, BindingResult bindingResult) {
        if (!Boolean.TRUE.equals(requestForm.getExperienceLevelEnabled())) {
            return;
        }

        String options = requestForm.getExperienceLevelOptions();
        if (options == null || options.isBlank()) {
            bindingResult.rejectValue("experienceLevelOptions", "experienceLevelOptions.required", "Добавьте хотя бы один вариант опыта или выключите поле опыта.");
        }
    }

    private String defaultNextPath(String slug, String next) {
        if (next == null || next.isBlank() || !next.equals("/lead/requests/" + slug)) {
            return "/lead/requests/" + slug;
        }
        return next;
    }
}

package com.teamwidget.controller;

import com.teamwidget.model.TeamRequest;
import com.teamwidget.service.CandidateApplicationService;
import com.teamwidget.service.TeamRequestService;
import com.teamwidget.web.ApplicationForm;
import jakarta.validation.Valid;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;

@Controller
@RequestMapping
public class PublicController {

    private final TeamRequestService teamRequestService;
    private final CandidateApplicationService candidateApplicationService;

    public PublicController(TeamRequestService teamRequestService, CandidateApplicationService candidateApplicationService) {
        this.teamRequestService = teamRequestService;
        this.candidateApplicationService = candidateApplicationService;
    }

    @GetMapping("/")
    public String home() {
        return "redirect:/pages/widget-demo.html";
    }

    @GetMapping("/products/{slug}")
    public String productPage(@PathVariable String slug, Model model) {
        TeamRequest teamRequest = teamRequestService.getBySlug(slug);
        return productPage(teamRequest, model);
    }

    @GetMapping("/pages/{pageName}.html")
    public String embeddedPage(@PathVariable String pageName, Model model) {
        TeamRequest teamRequest = teamRequestService.getByEmbedPagePath("/pages/" + pageName + ".html");
        return productPage(teamRequest, model);
    }

    private String productPage(TeamRequest teamRequest, Model model) {
        model.addAttribute("teamRequest", teamRequest);
        model.addAttribute("applicationCount", candidateApplicationService.countForRequest(teamRequest));
        return "product-page";
    }

    @GetMapping("/requests/{slug}/apply")
    public String applicationPage(@PathVariable String slug, Model model) {
        TeamRequest teamRequest = teamRequestService.getBySlug(slug);
        model.addAttribute("teamRequest", teamRequest);
        model.addAttribute("applicationForm", new ApplicationForm());
        return "application-form";
    }

    @PostMapping("/requests/{slug}/apply")
    public String submitApplication(
            @PathVariable String slug,
            @Valid @ModelAttribute("applicationForm") ApplicationForm applicationForm,
            BindingResult bindingResult,
            Model model,
            RedirectAttributes redirectAttributes
    ) {
        TeamRequest teamRequest = teamRequestService.getBySlug(slug);
        validateExperienceLevel(teamRequest, applicationForm, bindingResult);
        if (bindingResult.hasErrors()) {
            model.addAttribute("teamRequest", teamRequest);
            return "application-form";
        }

        candidateApplicationService.createApplication(teamRequest, applicationForm);
        redirectAttributes.addFlashAttribute("successMessage", "Заявка отправлена. Команда увидит её в панели тимлида.");
        return "redirect:/requests/" + slug + "/apply/success";
    }

    @GetMapping("/requests/{slug}/apply/success")
    public String successPage(@PathVariable String slug, Model model) {
        TeamRequest teamRequest = teamRequestService.getBySlug(slug);
        model.addAttribute("teamRequest", teamRequest);
        return "application-success";
    }

    private void validateExperienceLevel(TeamRequest teamRequest, ApplicationForm applicationForm, BindingResult bindingResult) {
        if (!teamRequest.isExperienceLevelEnabled()) {
            return;
        }

        String experienceLevel = applicationForm.getExperienceLevel();
        if (experienceLevel == null || experienceLevel.isBlank()) {
            bindingResult.rejectValue("experienceLevel", "experienceLevel.required", "Выберите уровень опыта.");
            return;
        }

        if (!teamRequest.getExperienceLevelOptionList().contains(experienceLevel)) {
            bindingResult.rejectValue("experienceLevel", "experienceLevel.invalid", "Выберите вариант из списка.");
        }
    }
}

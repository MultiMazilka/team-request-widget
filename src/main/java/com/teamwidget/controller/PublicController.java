package com.teamwidget.controller;

import com.teamwidget.model.TeamRequest;
import com.teamwidget.service.ApplicationFormValidator;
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
    private final ApplicationFormValidator applicationFormValidator;

    public PublicController(
            TeamRequestService teamRequestService,
            CandidateApplicationService candidateApplicationService,
            ApplicationFormValidator applicationFormValidator
    ) {
        this.teamRequestService = teamRequestService;
        this.candidateApplicationService = candidateApplicationService;
        this.applicationFormValidator = applicationFormValidator;
    }

    @GetMapping("/")
    public String home() {
        return "redirect:/pages/widget-demo.html";
    }

    @GetMapping("/pages/{pageName}.html")
    public String embeddedPage(@PathVariable String pageName, Model model) {
        TeamRequest teamRequest = teamRequestService.getByEmbedPagePath("/pages/" + pageName + ".html");
        model.addAttribute("teamRequest", teamRequest);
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
        applicationFormValidator.validateExperienceLevel(teamRequest, applicationForm, bindingResult);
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
}

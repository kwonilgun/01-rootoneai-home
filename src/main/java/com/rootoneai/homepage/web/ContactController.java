package com.rootoneai.homepage.web;

import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;

import com.rootoneai.homepage.contact.ContactForm;
import com.rootoneai.homepage.contact.ContactInquiryService;

import jakarta.validation.Valid;

@Controller
public class ContactController {

	private final ContactInquiryService contactInquiryService;

	public ContactController(ContactInquiryService contactInquiryService) {
		this.contactInquiryService = contactInquiryService;
	}

	@GetMapping("/contact")
	public String contact(Model model) {
		if (!model.containsAttribute("contactForm")) {
			model.addAttribute("contactForm", new ContactForm());
		}
		model.addAttribute("pageTitle", "문의하기 | ROOTONE AI");
		model.addAttribute("active", "contact");
		return "contact";
	}

	@PostMapping("/contact")
	public String submit(
			@Valid @ModelAttribute("contactForm") ContactForm contactForm,
			BindingResult bindingResult,
			Model model,
			RedirectAttributes redirectAttributes) {
		if (bindingResult.hasErrors()) {
			model.addAttribute("pageTitle", "문의하기 | ROOTONE AI");
			model.addAttribute("active", "contact");
			return "contact";
		}

		contactInquiryService.receive(contactForm);
		redirectAttributes.addFlashAttribute("submitted", true);
		return "redirect:/contact";
	}

}

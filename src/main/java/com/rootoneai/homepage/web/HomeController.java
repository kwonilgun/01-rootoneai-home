package com.rootoneai.homepage.web;

import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;

import com.rootoneai.homepage.catalog.SiteCatalog;
import com.rootoneai.homepage.notice.NoticeService;

@Controller
public class HomeController {

	private final SiteCatalog siteCatalog;
	private final NoticeService noticeService;

	public HomeController(SiteCatalog siteCatalog, NoticeService noticeService) {
		this.siteCatalog = siteCatalog;
		this.noticeService = noticeService;
	}

	@GetMapping("/")
	public String home(Model model) {
		model.addAttribute("pageTitle", "ROOTONE AI");
		model.addAttribute("active", "home");
		model.addAttribute("services", siteCatalog.services());
		model.addAttribute("cases", siteCatalog.cases());
		model.addAttribute("notices", noticeService.findLatest());
		return "index";
	}

	@GetMapping("/about")
	public String about(Model model) {
		model.addAttribute("pageTitle", "회사소개 | ROOTONE AI");
		model.addAttribute("active", "about");
		return "about";
	}

	@GetMapping("/services")
	public String services(Model model) {
		model.addAttribute("pageTitle", "서비스·솔루션 | ROOTONE AI");
		model.addAttribute("active", "services");
		model.addAttribute("services", siteCatalog.services());
		return "services";
	}

	@GetMapping("/cases")
	public String cases(Model model) {
		model.addAttribute("pageTitle", "수행사례 | ROOTONE AI");
		model.addAttribute("active", "cases");
		model.addAttribute("cases", siteCatalog.cases());
		return "cases";
	}

}

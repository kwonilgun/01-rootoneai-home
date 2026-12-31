package com.rootoneai.homepage.web;

import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;

import com.rootoneai.homepage.notice.Notice;
import com.rootoneai.homepage.notice.NoticeService;

@Controller
public class NoticeController {

	private final NoticeService noticeService;

	public NoticeController(NoticeService noticeService) {
		this.noticeService = noticeService;
	}

	@GetMapping("/notices")
	public String list(Model model) {
		model.addAttribute("pageTitle", "공지사항 | ROOTONE AI");
		model.addAttribute("active", "notices");
		model.addAttribute("notices", noticeService.findAll());
		return "notices";
	}

	@GetMapping("/notices/{id}")
	public String detail(@PathVariable Long id, Model model) {
		Notice notice = noticeService.get(id);
		model.addAttribute("pageTitle", notice.getTitle() + " | ROOTONE AI");
		model.addAttribute("active", "notices");
		model.addAttribute("notice", notice);
		return "notice-detail";
	}

}

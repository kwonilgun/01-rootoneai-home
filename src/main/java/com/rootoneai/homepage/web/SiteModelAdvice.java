package com.rootoneai.homepage.web;

import org.springframework.web.bind.annotation.ControllerAdvice;
import org.springframework.web.bind.annotation.ModelAttribute;

@ControllerAdvice
public class SiteModelAdvice {

	@ModelAttribute("companyName")
	public String companyName() {
		return "루트원에이아이 주식회사";
	}

	@ModelAttribute("brandName")
	public String brandName() {
		return "ROOTONE AI";
	}

	@ModelAttribute("businessNumber")
	public String businessNumber() {
		return "616-88-01495";
	}

	@ModelAttribute("foundedYear")
	public String foundedYear() {
		return "2020";
	}

	@ModelAttribute("ceoName")
	public String ceoName() {
		return "권일근";
	}

	@ModelAttribute("companyAddress")
	public String companyAddress() {
		return "경기도 하남시 미사강변로 165 현대 클러스터 한강미사 3차 BA301호";
	}

	@ModelAttribute("companyPhone")
	public String companyPhone() {
		return "070-7593-1874";
	}

}

package com.rootoneai.homepage.contact;

import jakarta.validation.constraints.AssertTrue;
import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;

public class ContactForm {

	@NotBlank(message = "이름을 입력해 주세요.")
	@Size(max = 40, message = "이름은 40자 이내로 입력해 주세요.")
	private String name;

	@Size(max = 80, message = "소속은 80자 이내로 입력해 주세요.")
	private String organization;

	@NotBlank(message = "이메일을 입력해 주세요.")
	@Email(message = "올바른 이메일 형식이 아닙니다.")
	@Size(max = 120, message = "이메일은 120자 이내로 입력해 주세요.")
	private String email;

	@Size(max = 30, message = "연락처는 30자 이내로 입력해 주세요.")
	private String phone;

	@NotBlank(message = "문의 유형을 선택해 주세요.")
	private String inquiryType;

	@Size(min = 10, max = 2000, message = "문의 내용은 10자 이상 2000자 이내로 입력해 주세요.")
	private String message;

	@AssertTrue(message = "개인정보 수집 및 이용에 동의해 주세요.")
	private boolean privacyAgreed;

	public String getName() {
		return name;
	}

	public void setName(String name) {
		this.name = name;
	}

	public String getOrganization() {
		return organization;
	}

	public void setOrganization(String organization) {
		this.organization = organization;
	}

	public String getEmail() {
		return email;
	}

	public void setEmail(String email) {
		this.email = email;
	}

	public String getPhone() {
		return phone;
	}

	public void setPhone(String phone) {
		this.phone = phone;
	}

	public String getInquiryType() {
		return inquiryType;
	}

	public void setInquiryType(String inquiryType) {
		this.inquiryType = inquiryType;
	}

	public String getMessage() {
		return message;
	}

	public void setMessage(String message) {
		this.message = message;
	}

	public boolean isPrivacyAgreed() {
		return privacyAgreed;
	}

	public void setPrivacyAgreed(boolean privacyAgreed) {
		this.privacyAgreed = privacyAgreed;
	}

}

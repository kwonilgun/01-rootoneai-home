package com.rootoneai.homepage.contact;

import java.time.Instant;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Lob;
import jakarta.persistence.Table;

@Entity
@Table(name = "contact_inquiries")
public class ContactInquiry {

	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	private Long id;

	@Column(nullable = false, length = 40)
	private String name;

	@Column(length = 80)
	private String organization;

	@Column(nullable = false, length = 120)
	private String email;

	@Column(length = 30)
	private String phone;

	@Column(nullable = false, length = 40)
	private String inquiryType;

	@Lob
	@Column(nullable = false)
	private String message;

	@Column(nullable = false)
	private Instant receivedAt;

	protected ContactInquiry() {
	}

	public ContactInquiry(
			String name,
			String organization,
			String email,
			String phone,
			String inquiryType,
			String message,
			Instant receivedAt) {
		this.name = name;
		this.organization = organization;
		this.email = email;
		this.phone = phone;
		this.inquiryType = inquiryType;
		this.message = message;
		this.receivedAt = receivedAt;
	}

	public Long getId() {
		return id;
	}

	public String getName() {
		return name;
	}

	public String getEmail() {
		return email;
	}

}

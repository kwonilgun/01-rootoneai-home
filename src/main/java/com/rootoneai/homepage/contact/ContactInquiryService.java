package com.rootoneai.homepage.contact;

import java.time.Instant;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
public class ContactInquiryService {

	private static final Logger log = LoggerFactory.getLogger(ContactInquiryService.class);

	private final ContactInquiryRepository contactInquiryRepository;

	public ContactInquiryService(ContactInquiryRepository contactInquiryRepository) {
		this.contactInquiryRepository = contactInquiryRepository;
	}

	@Transactional
	public void receive(ContactForm form) {
		ContactInquiry inquiry = new ContactInquiry(
				form.getName().trim(),
				blankToNull(form.getOrganization()),
				form.getEmail().trim(),
				blankToNull(form.getPhone()),
				form.getInquiryType().trim(),
				form.getMessage().trim(),
				Instant.now());
		contactInquiryRepository.save(inquiry);
		log.info("Received ROOTONE AI inquiry from {} ({})", inquiry.getName(), inquiry.getEmail());
	}

	private String blankToNull(String value) {
		if (value == null || value.isBlank()) {
			return null;
		}
		return value.trim();
	}

}

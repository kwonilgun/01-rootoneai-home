package com.rootoneai.homepage.notice;

import java.time.LocalDate;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Lob;
import jakarta.persistence.Table;

@Entity
@Table(name = "notices")
public class Notice {

	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	private Long id;

	@Column(nullable = false, length = 160)
	private String title;

	@Lob
	@Column(nullable = false)
	private String content;

	@Column(nullable = false)
	private LocalDate publishedOn;

	@Column(nullable = false)
	private boolean pinned;

	protected Notice() {
	}

	public Notice(String title, String content, LocalDate publishedOn, boolean pinned) {
		this.title = title;
		this.content = content;
		this.publishedOn = publishedOn;
		this.pinned = pinned;
	}

	public Long getId() {
		return id;
	}

	public String getTitle() {
		return title;
	}

	public String getContent() {
		return content;
	}

	public LocalDate getPublishedOn() {
		return publishedOn;
	}

	public boolean isPinned() {
		return pinned;
	}

}

package com.rootoneai.homepage.notice;

import java.util.List;

import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.web.server.ResponseStatusException;

@Service
@Transactional(readOnly = true)
public class NoticeService {

	private final NoticeRepository noticeRepository;

	public NoticeService(NoticeRepository noticeRepository) {
		this.noticeRepository = noticeRepository;
	}

	public List<Notice> findAll() {
		return noticeRepository.findAllByOrderByPinnedDescPublishedOnDescIdDesc();
	}

	public List<Notice> findLatest() {
		return noticeRepository.findTop3ByOrderByPinnedDescPublishedOnDescIdDesc();
	}

	public Notice get(Long id) {
		return noticeRepository.findById(id)
				.orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND, "공지사항을 찾을 수 없습니다."));
	}

}

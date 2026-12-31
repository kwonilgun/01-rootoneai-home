package com.rootoneai.homepage.notice;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;

public interface NoticeRepository extends JpaRepository<Notice, Long> {

	List<Notice> findAllByOrderByPinnedDescPublishedOnDescIdDesc();

	List<Notice> findTop3ByOrderByPinnedDescPublishedOnDescIdDesc();

}

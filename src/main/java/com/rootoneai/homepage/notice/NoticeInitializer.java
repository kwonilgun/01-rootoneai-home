package com.rootoneai.homepage.notice;

import java.time.LocalDate;

import org.springframework.boot.CommandLineRunner;
import org.springframework.stereotype.Component;

@Component
public class NoticeInitializer implements CommandLineRunner {

	private final NoticeRepository noticeRepository;

	public NoticeInitializer(NoticeRepository noticeRepository) {
		this.noticeRepository = noticeRepository;
	}

	@Override
	public void run(String... args) {
		if (noticeRepository.count() > 0) {
			return;
		}

		noticeRepository.save(new Notice(
				"ROOTONE AI 홈페이지를 새로 열었습니다",
				"""
				루트원에이아이 주식회사 홈페이지를 새롭게 단장했습니다.
				회사소개, 서비스·솔루션, 수행사례, 공지사항, 문의하기를 한곳에서 확인하실 수 있습니다.
				제품 소개와 협업 문의는 문의하기 메뉴를 이용해 주세요.
				""".strip(),
				LocalDate.of(2026, 12, 31),
				true));

		noticeRepository.save(new Notice(
				"오존소독기, 에그발란스, 링크메디인 소개 안내",
				"""
				수행사례 메뉴에서 오존소독기 앱, 에그발란스 웹앱, 링크메디인 앱을 소개합니다.
				에그발란스는 코스톨라니 달걀 단계에 맞춰 목표 비중과 보유 자산의 괴리를 보여 주는 웹앱입니다.
				링크메디인은 피부과 병원과 의사를 연결하는 앱입니다.
				""".strip(),
				LocalDate.of(2026, 12, 20),
				false));

		noticeRepository.save(new Notice(
				"교육용 앱 플랫폼 연구·개발 안내",
				"""
				루트원에이아이는 아이들을 위한 교육용 앱 플랫폼을 연구·개발하고 있습니다.
				학습 콘텐츠를 앱 경험으로 연결하는 방향과 관련한 협업 문의를 받고 있습니다.
				""".strip(),
				LocalDate.of(2026, 11, 12),
				false));

		noticeRepository.save(new Notice(
				"문의 접수 및 회신 안내",
				"""
				홈페이지 문의하기를 통해 남겨 주신 내용은 확인 후 입력하신 이메일로 연락드립니다.
				서비스·솔루션, 수행 협업, 제품 소개, 기술 파트너십 문의를 받습니다.
				""".strip(),
				LocalDate.of(2026, 10, 8),
				false));
	}

}

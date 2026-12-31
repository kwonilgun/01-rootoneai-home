package com.rootoneai.homepage;

import static org.hamcrest.Matchers.containsString;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.get;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.post;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.content;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.redirectedUrl;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.view;

import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.boot.webmvc.test.autoconfigure.AutoConfigureMockMvc;
import org.springframework.test.web.servlet.MockMvc;

@SpringBootTest
@AutoConfigureMockMvc
class HomepageControllerTests {

	@Autowired
	private MockMvc mockMvc;

	@Test
	void homePageShowsBrandAndMenus() throws Exception {
		mockMvc.perform(get("/"))
				.andExpect(status().isOk())
				.andExpect(view().name("index"))
				.andExpect(content().string(containsString("ROOTONE")))
				.andExpect(content().string(containsString("/css/app.css")))
				.andExpect(content().string(containsString("/img/home_land.jpg")))
				.andExpect(content().string(containsString("/img/logo.png")))
				.andExpect(content().string(containsString("회사소개")))
				.andExpect(content().string(containsString("서비스·솔루션")))
				.andExpect(content().string(containsString("수행사례")))
				.andExpect(content().string(containsString("공지사항")))
				.andExpect(content().string(containsString("문의하기")))
				.andExpect(content().string(containsString("오존소독기")))
				.andExpect(content().string(containsString("에그발란스")))
				.andExpect(content().string(containsString("링크메디인")));
	}

	@Test
	void mainPagesRender() throws Exception {
		mockMvc.perform(get("/about"))
				.andExpect(status().isOk())
				.andExpect(view().name("about"))
				.andExpect(content().string(containsString("루트원에이아이")))
				.andExpect(content().string(containsString("에그발란스 웹앱")))
				.andExpect(content().string(containsString("링크메디인 앱")));

		mockMvc.perform(get("/services"))
				.andExpect(status().isOk())
				.andExpect(view().name("services"))
				.andExpect(content().string(containsString("AI 앱·웹앱 개발")))
				.andExpect(content().string(containsString("교육용 앱 플랫폼")));

		mockMvc.perform(get("/cases"))
				.andExpect(status().isOk())
				.andExpect(view().name("cases"))
				.andExpect(content().string(containsString("에그발란스 웹앱")))
				.andExpect(content().string(containsString("코스톨라니 달걀")))
				.andExpect(content().string(containsString("링크메디인 앱")));

		mockMvc.perform(get("/notices"))
				.andExpect(status().isOk())
				.andExpect(view().name("notices"))
				.andExpect(content().string(containsString("ROOTONE AI 홈페이지를 새로 열었습니다")));
	}

	@Test
	void noticeDetailRenders() throws Exception {
		mockMvc.perform(get("/notices/1"))
				.andExpect(status().isOk())
				.andExpect(view().name("notice-detail"))
				.andExpect(content().string(containsString("ROOTONE AI 홈페이지를 새로 열었습니다")));
	}

	@Test
	void contactFormRejectsEmptySubmission() throws Exception {
		mockMvc.perform(post("/contact"))
				.andExpect(status().isOk())
				.andExpect(view().name("contact"))
				.andExpect(content().string(containsString("이름을 입력해 주세요.")));
	}

	@Test
	void contactFormAcceptsValidInquiry() throws Exception {
		mockMvc.perform(post("/contact")
						.param("name", "김하늘")
						.param("organization", "루트피부과")
						.param("email", "clinic@example.com")
						.param("phone", "010-0000-0000")
						.param("inquiryType", "링크메디인")
						.param("message", "링크메디인 앱 도입을 문의합니다.")
						.param("privacyAgreed", "true"))
				.andExpect(status().is3xxRedirection())
				.andExpect(redirectedUrl("/contact"));
	}

}

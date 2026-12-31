package com.rootoneai.homepage;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

@SpringBootApplication
public class HomepageApplication {

	public static void main(String[] args) {
		DotEnvLoader.load();
		SpringApplication.run(HomepageApplication.class, args);
	}

}

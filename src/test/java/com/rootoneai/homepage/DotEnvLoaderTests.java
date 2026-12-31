package com.rootoneai.homepage;

import static org.assertj.core.api.Assertions.assertThat;

import java.nio.charset.StandardCharsets;
import java.nio.file.Files;
import java.nio.file.Path;

import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.io.TempDir;

class DotEnvLoaderTests {

	@TempDir
	Path tempDir;

	@AfterEach
	void clearLoadedProperties() {
		System.clearProperty("DOTENV_TEST_TOKEN");
		System.clearProperty("DOTENV_TEST_QUOTED");
	}

	@Test
	void loadsValuesFromEnvFile() throws Exception {
		Path envFile = tempDir.resolve(".env");
		Files.writeString(envFile, """
				# comment
				DOTENV_TEST_TOKEN=abc123
				export DOTENV_TEST_QUOTED="hello world"
				""", StandardCharsets.UTF_8);

		DotEnvLoader.load(envFile);

		assertThat(System.getProperty("DOTENV_TEST_TOKEN")).isEqualTo("abc123");
		assertThat(System.getProperty("DOTENV_TEST_QUOTED")).isEqualTo("hello world");
	}

}

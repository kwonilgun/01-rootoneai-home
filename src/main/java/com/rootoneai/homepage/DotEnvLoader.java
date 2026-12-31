package com.rootoneai.homepage;

import java.io.IOException;
import java.nio.charset.StandardCharsets;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.List;

final class DotEnvLoader {

	private DotEnvLoader() {
	}

	static void load() {
		load(Path.of(".env"));
	}

	static void load(Path envFile) {
		if (!Files.isRegularFile(envFile)) {
			return;
		}

		List<String> lines;
		try {
			lines = Files.readAllLines(envFile, StandardCharsets.UTF_8);
		}
		catch (IOException ex) {
			throw new IllegalStateException("Failed to read " + envFile.toAbsolutePath(), ex);
		}

		for (String rawLine : lines) {
			String line = rawLine.strip();
			if (line.isEmpty() || line.startsWith("#")) {
				continue;
			}
			if (line.startsWith("export ")) {
				line = line.substring("export ".length()).strip();
			}

			int separator = line.indexOf('=');
			if (separator <= 0) {
				continue;
			}

			String key = line.substring(0, separator).strip();
			String value = unquote(line.substring(separator + 1).strip());
			if (key.isEmpty()) {
				continue;
			}
			if (System.getenv(key) == null && System.getProperty(key) == null) {
				System.setProperty(key, value);
			}
		}
	}

	private static String unquote(String value) {
		if (value.length() >= 2) {
			char first = value.charAt(0);
			char last = value.charAt(value.length() - 1);
			if ((first == '"' && last == '"') || (first == '\'' && last == '\'')) {
				return value.substring(1, value.length() - 1);
			}
		}
		return value;
	}

}

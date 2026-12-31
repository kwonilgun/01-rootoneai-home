package com.rootoneai.homepage.tunnel;

import java.io.IOException;
import java.nio.charset.StandardCharsets;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.attribute.PosixFilePermission;
import java.util.ArrayList;
import java.util.EnumSet;
import java.util.List;
import java.util.Locale;
import java.util.Optional;
import java.util.concurrent.TimeUnit;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.boot.context.event.ApplicationReadyEvent;
import org.springframework.context.event.EventListener;
import org.springframework.stereotype.Component;

import jakarta.annotation.PreDestroy;

@Component
public class CloudflareTunnelLauncher {

	private static final Logger log = LoggerFactory.getLogger(CloudflareTunnelLauncher.class);

	private final boolean enabled;
	private final String token;
	private final String command;

	private Process tunnelProcess;
	private Path tokenFile;

	public CloudflareTunnelLauncher(
			@Value("${cloudflare.tunnel.enabled:true}") boolean enabled,
			@Value("${cloudflare.tunnel.token:}") String token,
			@Value("${cloudflare.tunnel.command:cloudflared}") String command) {
		this.enabled = enabled;
		this.token = token == null ? "" : token.strip();
		this.command = command == null || command.isBlank() ? "cloudflared" : command.strip();
	}

	@EventListener(ApplicationReadyEvent.class)
	public synchronized void startTunnel() {
		if (!enabled) {
			log.info("Cloudflare tunnel is disabled");
			return;
		}
		if (token.isBlank()) {
			log.warn("Cloudflare tunnel token is missing. Set CLOUDFLARE_TUNNEL_TOKEN in .env");
			return;
		}
		if (isHomepageTunnelAlreadyRunning()) {
			log.info("Cloudflare tunnel is already running");
			return;
		}

		String cloudflared = resolveCloudflaredCommand();
		if (cloudflared == null) {
			log.error("cloudflared was not found. Install it and restart the application");
			return;
		}

		try {
			tokenFile = writeTokenFile(token);
			List<String> commandLine = List.of(cloudflared, "tunnel", "run", "--token-file", tokenFile.toString());
			ProcessBuilder builder = new ProcessBuilder(commandLine);
			builder.redirectErrorStream(true);
			builder.redirectOutput(ProcessBuilder.Redirect.INHERIT);
			tunnelProcess = builder.start();
			log.info("Cloudflare tunnel started");
		}
		catch (IOException ex) {
			deleteTokenFile();
			log.error("Failed to start Cloudflare tunnel", ex);
		}
	}

	@PreDestroy
	public synchronized void stopTunnel() {
		if (tunnelProcess != null && tunnelProcess.isAlive()) {
			tunnelProcess.destroy();
			try {
				if (!tunnelProcess.waitFor(5, TimeUnit.SECONDS)) {
					tunnelProcess.destroyForcibly();
				}
			}
			catch (InterruptedException ex) {
				Thread.currentThread().interrupt();
				tunnelProcess.destroyForcibly();
			}
			log.info("Cloudflare tunnel stopped");
		}
		tunnelProcess = null;
		deleteTokenFile();
	}

	private boolean isHomepageTunnelAlreadyRunning() {
		return ProcessHandle.allProcesses()
				.map(process -> process.info().commandLine().orElse(""))
				.anyMatch(CloudflareTunnelLauncher::isHomepageTunnelCommand);
	}

	static boolean isHomepageTunnelCommand(String commandLine) {
		if (commandLine == null || commandLine.isBlank()) {
			return false;
		}
		String normalized = commandLine.toLowerCase(Locale.ROOT);
		if (!normalized.contains("cloudflared") || !normalized.contains("tunnel") || !normalized.contains("run")) {
			return false;
		}
		return normalized.contains("--token")
				|| normalized.contains("--token-file")
				|| normalized.contains("tunnel run --token");
	}

	private String resolveCloudflaredCommand() {
		List<String> candidates = new ArrayList<>();
		candidates.add(command);
		candidates.add("/opt/homebrew/bin/cloudflared");
		candidates.add("/usr/local/bin/cloudflared");

		for (String candidate : candidates) {
			if (candidate.contains("/") && Files.isExecutable(Path.of(candidate))) {
				return candidate;
			}
			if (!candidate.contains("/") && isOnPath(candidate)) {
				return candidate;
			}
		}
		return null;
	}

	private boolean isOnPath(String executable) {
		String path = System.getenv("PATH");
		if (path == null || path.isBlank()) {
			return false;
		}
		for (String directory : path.split(":")) {
			if (!directory.isBlank() && Files.isExecutable(Path.of(directory, executable))) {
				return true;
			}
		}
		return false;
	}

	private Path writeTokenFile(String tunnelToken) throws IOException {
		Path file = Files.createTempFile("cloudflared-token-", ".txt");
		Files.writeString(file, tunnelToken, StandardCharsets.UTF_8);
		try {
			Files.setPosixFilePermissions(file, EnumSet.of(
					PosixFilePermission.OWNER_READ,
					PosixFilePermission.OWNER_WRITE));
		}
		catch (UnsupportedOperationException ignored) {
			file.toFile().setReadable(false, false);
			file.toFile().setWritable(false, false);
			file.toFile().setReadable(true, true);
			file.toFile().setWritable(true, true);
		}
		file.toFile().deleteOnExit();
		return file;
	}

	private void deleteTokenFile() {
		Optional.ofNullable(tokenFile).ifPresent(file -> {
			try {
				Files.deleteIfExists(file);
			}
			catch (IOException ex) {
				log.warn("Failed to delete temporary tunnel token file");
			}
		});
		tokenFile = null;
	}

}

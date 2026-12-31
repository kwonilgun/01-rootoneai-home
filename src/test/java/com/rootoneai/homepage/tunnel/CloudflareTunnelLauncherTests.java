package com.rootoneai.homepage.tunnel;

import static org.assertj.core.api.Assertions.assertThat;

import org.junit.jupiter.api.Test;

class CloudflareTunnelLauncherTests {

	@Test
	void detectsHomepageTunnelCommands() {
		assertThat(CloudflareTunnelLauncher.isHomepageTunnelCommand(
				"cloudflared tunnel run --token example")).isTrue();
		assertThat(CloudflareTunnelLauncher.isHomepageTunnelCommand(
				"cloudflared tunnel run --token-file /tmp/cloudflared-token.txt")).isTrue();
		assertThat(CloudflareTunnelLauncher.isHomepageTunnelCommand(
				"cloudflared tunnel run rebalancing")).isFalse();
	}

}

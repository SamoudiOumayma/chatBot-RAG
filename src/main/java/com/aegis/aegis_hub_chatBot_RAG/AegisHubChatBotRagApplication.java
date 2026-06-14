package com.aegis.aegis_hub_chatBot_RAG;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.cloud.client.discovery.EnableDiscoveryClient;
import org.springframework.data.jpa.repository.config.EnableJpaAuditing;
import org.springframework.scheduling.annotation.EnableAsync;

@SpringBootApplication
@EnableDiscoveryClient
@EnableJpaAuditing
@EnableAsync
public class AegisHubChatBotRagApplication {

	public static void main(String[] args) {
		SpringApplication.run(AegisHubChatBotRagApplication.class, args);
	}
}

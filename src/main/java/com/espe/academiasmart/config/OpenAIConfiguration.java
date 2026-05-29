package com.espe.academiasmart.config;

import com.espe.academiasmart.ai.PublicidadAIService;
import dev.langchain4j.model.openai.OpenAiChatModel;
import dev.langchain4j.service.AiServices;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
public class OpenAIConfiguration {

    @Bean
    public OpenAiChatModel modeloOpenAI() {
        return OpenAiChatModel.builder()
                .apiKey(System.getenv("OPENAI_API_KEY"))
                .modelName("gpt-4o-mini")
                .build();
    }

    @Bean
    public PublicidadAIService publicidadAIService(OpenAiChatModel modelo) {
        return AiServices.create(
                PublicidadAIService.class,
                modelo
        );
    }
}

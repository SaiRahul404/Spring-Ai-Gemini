package com.example.genaisdk.config;

import com.example.genaisdk.advisor.CompactingChatMemoryAdvisor;
import org.springframework.ai.chat.memory.ChatMemory;
import org.springframework.ai.chat.memory.MessageWindowChatMemory;
import org.springframework.ai.chat.model.ChatModel;
import org.springframework.ai.google.genai.GoogleGenAiChatModel;
import org.springframework.beans.factory.annotation.Qualifier;
import org.springframework.boot.context.properties.EnableConfigurationProperties;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.context.annotation.Primary;

@Configuration
@EnableConfigurationProperties(CompactingMemoryProperties.class)
public class ChatMemoryConfiguration {

    @Bean
    public ChatMemory regularChatMemory() {
        return MessageWindowChatMemory.builder()
                .maxMessages(20)
                .build();
    }

    @Bean
    public ChatMemory compactingChatMemory() {
        return MessageWindowChatMemory.builder()
                .maxMessages(20)
                .build();
    }

    @Bean
    @Primary
    @Qualifier("geminiChatModel")
    public ChatModel geminiChatModel(GoogleGenAiChatModel googleGenAiChatModel) {
        return googleGenAiChatModel;
    }

    @Bean
    public CompactingChatMemoryAdvisor compactingChatMemoryAdvisor(
            ChatMemory compactingChatMemory,
            @Qualifier("geminiChatModel") ChatModel geminiChatModel,
            CompactingMemoryProperties properties) {
        return new CompactingChatMemoryAdvisor(
                compactingChatMemory,
                geminiChatModel,
                properties.maxMessages(),
                properties.compactThreshold(),
                properties.messagesToCompact()
        );
    }
}

package com.example.genaisdk;

import org.springframework.ai.chat.client.ChatClient;
import org.springframework.ai.chat.client.advisor.MessageChatMemoryAdvisor;
import org.springframework.ai.chat.memory.ChatMemory;
import org.springframework.ai.chat.model.ChatResponse;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class ChatController {

    private final ChatClient client;

    public ChatController(ChatClient.Builder builder, ChatMemory regularChatMemory) {
        this.client = builder
                .defaultAdvisors(MessageChatMemoryAdvisor.builder(regularChatMemory).build())
                .build();
    }

    @GetMapping("/")
    public ChatResponse chat() {
        return client.prompt().user("Tell me about Gemini AI")
                .call().chatResponse();
    }

    @GetMapping("/memory")
    public String chatMessage(@RequestParam String message) {
        return client.prompt()
                .user(message)
                .call()
                .content();
    }
}

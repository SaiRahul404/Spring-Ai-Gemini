package com.example.genaisdk;

import com.example.genaisdk.advisor.CompactingChatMemoryAdvisor;
import org.springframework.ai.chat.client.ChatClient;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/compact")
public class CompactingChatMemoryController {

    private final ChatClient chatClient;

    private final CompactingChatMemoryAdvisor compactingChatMemoryAdvisor;

    public CompactingChatMemoryController(ChatClient.Builder builder, CompactingChatMemoryAdvisor compactingChatMemoryAdvisor) {
        this.compactingChatMemoryAdvisor = compactingChatMemoryAdvisor;
        this.chatClient = builder
                .defaultAdvisors(compactingChatMemoryAdvisor)
                .build();
    }

    @GetMapping("/memory")
    public String chat(@RequestParam String message) {
        return chatClient.prompt()
                .user(message)
                .call()
                .content();
    }

    @GetMapping("/trigger")
    public String triggerCompact() {
        return compactingChatMemoryAdvisor.compact();
    }

    @GetMapping("/clear")
    public String clearMemory() {
        return compactingChatMemoryAdvisor.clear();
    }

}

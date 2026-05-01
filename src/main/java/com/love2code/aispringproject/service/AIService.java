package com.love2code.aispringproject.service;

import org.springframework.ai.chat.client.ChatClient;
import org.springframework.stereotype.Service;

@Service
public class AIService {

    private final ChatClient chatClient;

    public AIService(ChatClient.Builder ollamaBuilder) {
        this.chatClient = ollamaBuilder.build();
    }

    public String askQuestion(String strPrompt) {
        return this.chatClient.prompt(strPrompt).call().content();
    }
}

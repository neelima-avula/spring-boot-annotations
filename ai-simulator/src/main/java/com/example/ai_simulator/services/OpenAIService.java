package com.example.ai_simulator.services;

import org.springframework.stereotype.Component;


public class OpenAIService implements LLMService{
    public OpenAIService(){
    }
    @Override
    public String generateResponse(String prompt) {
        return "OPENAI generated Response"+prompt;
    }
}

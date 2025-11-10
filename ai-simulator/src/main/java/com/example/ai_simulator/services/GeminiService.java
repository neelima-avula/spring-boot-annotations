package com.example.ai_simulator.services;

import org.springframework.context.annotation.Primary;
import org.springframework.stereotype.Component;


public class GeminiService implements LLMService{

    public GeminiService(){
        System.out.println("GEMINI ----------");
    }
    @Override
    public String generateResponse(String prompt) {
        return "Gemini Service"+ prompt;
    }
}

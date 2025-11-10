package com.example.ai_simulator.controllers;

import com.example.ai_simulator.services.LLMService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Qualifier;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.context.annotation.Lazy;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class LLMController {
    private final LLMService llmService;
    @Value("${application.ai.model}")
    private String model;


    @Autowired
    public LLMController(@Lazy LLMService service){
        this.llmService = service;
    }


    @GetMapping("llm-response")
    public String ask(@RequestParam String prompt){

        return llmService.generateResponse(prompt);
    }

}

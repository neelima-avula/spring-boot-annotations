package com.example.ai_simulator.configuration;

import com.example.ai_simulator.services.GeminiService;
import com.example.ai_simulator.services.LLMService;
import com.example.ai_simulator.services.OpenAIService;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.context.annotation.Lazy;
import org.springframework.context.annotation.Scope;

@Configuration
public class ModelConfiguration {


    @Bean
    @Scope("singleton")
    public LLMService modelName(@Value("${application.ai.model}") String model){
        System.out.println("------------");
        System.out.println(model);

        if(model.equals("openai"))
        return new OpenAIService();
        else
            return new GeminiService();
    }
}

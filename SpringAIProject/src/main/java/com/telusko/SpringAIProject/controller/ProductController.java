package com.telusko.SpringAIProject.controller;

import com.telusko.SpringAIProject.ai.OpenAiService;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/products")
@RequiredArgsConstructor
public class ProductController {

    private final OpenAiService openAiService;

    @GetMapping("/ask")
    public String ask(@RequestParam String q)
    {
        return openAiService.ask(q);
    }



}

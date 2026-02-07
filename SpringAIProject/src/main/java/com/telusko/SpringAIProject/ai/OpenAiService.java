package com.telusko.SpringAIProject.ai;

import org.springframework.ai.chat.client.ChatClient;
import lombok.*;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class OpenAiService {

    private final ChatClient chatClient;

    public String ask(String question)
    {
        var response=chatClient
                .prompt()
                .user(question)
                .call();

        return response.chatResponse()
                .getResult()
                .getOutput()
                .getText();
    }
}

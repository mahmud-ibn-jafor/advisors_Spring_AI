package org.example.springaiollama.Service;

import org.example.springaiollama.Entity.Tut;
import org.springframework.ai.chat.client.ChatClient;
import org.springframework.ai.chat.prompt.Prompt;
import org.springframework.ai.chat.prompt.PromptTemplate;
import org.springframework.ai.chat.prompt.SystemPromptTemplate;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.core.io.Resource;
import org.springframework.stereotype.Service;

import java.util.Map;

import static com.fasterxml.classmate.AnnotationOverrides.builder;

@Service
public class ChatServiceImp implements ChatService {

    @Value("classpath:/prompts/user-message.st")
    private Resource userMessage;

    @Value("classpath:/prompts/system-message.st")
    private Resource systemMessage;

    private ChatClient chatClient;

    public ChatServiceImp(ChatClient chatClient)
    {
        this.chatClient = chatClient;
    }

    @Override
    public String chatTemplate(String query) {


        return this.chatClient
                .prompt()
                .system(system ->
                        system.text(this.systemMessage))
                .user(user ->
                        user.text(this.userMessage).param("concept", query))
                .call()
                .content()
                ;

    }


}

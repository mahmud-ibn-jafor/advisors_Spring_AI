package org.example.springaiollama;

import org.example.springaiollama.Service.ChatService;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;

@SpringBootTest
class SpringAiOllamaApplicationTests {

    @Test
    void contextLoads() {
    }

    @Autowired
    private ChatService chatService;
    @Test
    void testTemplateRender()
    {
        System.out.println("Template Renderer");

        String output=this.chatService.chatTemplate();
        System.out.println(output);
    }

}

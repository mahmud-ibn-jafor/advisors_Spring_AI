package org.example.springaiollama.controller;

import org.example.springaiollama.Entity.Tut;
import org.example.springaiollama.Service.ChatService;
import org.example.springaiollama.Service.ChatServiceImp;
import org.springframework.ai.chat.client.ChatClient;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping
public class ChatController {

//    private ChatClient chatClient;

    private ChatService chatService;
//    public ChatController(ChatClient.Builder builder) {
//        this.chatClient = builder.build();
//
//    }


    public ChatController(ChatService chatService) {
        this.chatService = chatService;
    }

    @GetMapping("/chat")
    public ResponseEntity<String> chat(
            @RequestParam(value = "q",required = true) String message){

//        String ResponseContent=this.chatClient.prompt(message).call().content();


        return ResponseEntity.ok(chatService.chat(message));
    }


}

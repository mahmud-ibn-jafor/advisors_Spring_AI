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

    public ChatServiceImp(ChatClient.Builder builder)
    {
        this.chatClient = builder.build();
    }
    @Override
    public String chat(String query) {

//        String prompt="who is the founder of nvidia";

        //call the llm for response

//        String content=chatClient
//                .prompt()
//                .user(prompt)
//                .system("as an expert in giving information")
//                .call()
//                .content();

        //another method to call llm

        Prompt prompt = new Prompt(query);

//        String content=chatClient
//                .prompt(prompt1)
//                .call()
//                .chatResponse()
//                .getResult()
//                .getOutput()
//                .getText();

        //with class entity
//        String tutorial =chatClient
//                .prompt(prompt)
//                .call()
//                .content();
//
//
//
////        String content=chatClient
////                .prompt(prompt1)
////                .call()
////                .content();
//
//
//        return tutorial;

        //another method of propmting pass direct in the fluentchatapi
        //modify this prompt and extra things to prompt make it more interactive
        String queryStr = "As an expert in coding and programing. Always write program in java . Now reply for this question :{query}";


//        prompt template
//        prompt
//        get prompt template from resources.....
        String tutorials = chatClient
                .prompt()
                .user(u -> u.text(queryStr).param("query", queryStr))
                .call()
                .content();
        return tutorials;
    }

    @Override
    public String chatTemplate() {

        //first step

//        PromptTemplate strTemplate=PromptTemplate.builder()
//                .template("What is {techname}? tell me also about{techExample} ")
//                .build();
//
//        //render the template
//
//        String renderedMessage=strTemplate.render(Map.of(
//                "techname","Spring",
//                "techExample","spring exception"
//        ));
//
//        Prompt prompt = new Prompt(renderedMessage);

//        var systemPromptTemplate= SystemPromptTemplate.builder()
//                .template("You are a helpful coding assistant. you are expert in coding. ")
//                .build();
//
//        var SystemMessage=systemPromptTemplate.createMessage();
//
//        var userPromptTemplate=PromptTemplate.builder().template("What is {techName}? tell me also about{techExample}").build();
//        var userPromptMessage=userPromptTemplate.createMessage(Map.of("techName","Spring",
//                "techExample","spring exception"));
//        Prompt prompt=new Prompt(SystemMessage,userPromptMessage);
//        return this.chatClient.prompt(prompt).call().content();



        //using flluetchatclient api

//        return  this.chatClient
//                .prompt()
//                .system(system-> system.text("You are a helpful coding assistant. you are expert  in coding"))
//                .user(user-> user
//                        .text("What is {techName}? tell me also about{techExample}")
//                        .param("techName", "Spring")
//                        .param("techExample","Spring exception"))
//                .call()
//                .content();


        // now using prompt in resource we can also make the llm work with the help of fluent chatApi
        return this.chatClient
                .prompt()
                .system(system ->
                        system.text(this.systemMessage))
                .user(user ->
                        user.text(this.userMessage).param("concept", "Python iteration"))
                .call()
                .content()
                ;

    }


}

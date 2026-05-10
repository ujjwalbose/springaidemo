package com.ujjwal.SpringAIDemo;

import org.springframework.ai.chat.client.ChatClient;
import org.springframework.ai.chat.model.ChatResponse;
import org.springframework.http.ResponseEntity;
import org.springframework.ai.ollama.OllamaChatModel;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/ollama")
@CrossOrigin("*")
public class OllamaController
{

    private ChatClient chatClient;

    public OllamaController(OllamaChatModel chatModel){
        this.chatClient = ChatClient.create(chatModel);
    }

    @GetMapping("/{message}")
    public ResponseEntity<String> getAnswer(@PathVariable String message){
        ChatResponse chatResponse = chatClient.prompt().call().chatResponse();
        System.out.println(chatResponse.getMetadata().getModel());
        System.out.println("Message received : " + message);
        String cresponse = chatResponse.getResult().getOutput().getText();
        System.out.println("Cresponse : " + cresponse);

        String response = chatClient.prompt(message).call().content();
        System.out.println("ChatClient : " + chatClient);
        System.out.println("Response : " + response);
        return ResponseEntity.ok(response);
    }
}

package cgi.es.myfirstaiapp.controller;

import org.springframework.ai.chat.client.ChatClient;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class ChatController {

    private final ChatClient chatClient;

    public ChatController(ChatClient chatClient) {
        this.chatClient = chatClient;
    }

    @GetMapping("/api/chat")
    public String chat(@RequestParam(value = "message", defaultValue = "Hola") String message) {
        return chatClient.prompt()
                .user(message)
                .call()
                .content();
    }
}

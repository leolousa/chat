package ai.fundamento.chat.controller;

import ai.fundamento.chat.service.ChatService;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class ChatController {

    private final ChatService service;

    public ChatController(ChatService service) {
        this.service = service;
    }

    String apiKey = System.getenv("OPENAI_API_KEY");

    @GetMapping("/chat")
    public String chat(@RequestParam String prompt) {
        return service.chat(prompt);

    }
}

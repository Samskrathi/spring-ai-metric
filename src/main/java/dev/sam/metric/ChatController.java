package dev.sam.metric;

import org.springframework.ai.chat.client.ChatClient;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class ChatController {

    private final ChatClient chatClient;

    public ChatController(ChatClient.Builder chatClient) {
        this.chatClient = chatClient.build();

    }

    @GetMapping("/short")
    public String shortMessage() {
        return chatClient.prompt()
                .user("when did the first human walk on the moon")
                .call()
                .content();
    }

    @GetMapping("/long")
    public String longMessage() {
        return chatClient.prompt()
                .user("write me a 1000 word story about a robot")
                .call()
                .content();
    }

}

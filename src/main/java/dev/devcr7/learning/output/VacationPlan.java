package dev.devcr7.learning.output;

import org.springframework.ai.chat.client.ChatClient;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class VacationPlan {

    private final ChatClient chatClient;

    public VacationPlan(ChatClient.Builder builder) {
        this.chatClient = builder.build();
    }

    @GetMapping("/vacation/unstructured")
    public String unstructured() {
        return chatClient.prompt()
                .user("Give me list of things to in vacation to spain, keep it precise")
                .call()
                .content();
    }

    @GetMapping("/vacation/structured")
    public Itinerary structured() {
        return chatClient.prompt()
                .user("Give me list of things to in vacation to spain, keep it precise")
                .call()
                .entity(Itinerary.class);
    }
}

package dev.devcr7.learning.prompt;

import org.springframework.ai.chat.client.ChatClient;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class ArticleController {

    private final ChatClient chatClient;

    public ArticleController(ChatClient.Builder builder) {
        this.chatClient = builder.build();
    }

    @GetMapping("/posts/new")
    public String newPost(@RequestParam(value = "topic", defaultValue = "JDK Virtual Threads") String topic) {
        var system = """
                blog post guidelines.
                
                1. Purpose & Length
                Purpose: Provide valuable, actionable insights on a specific topic.
                
                Length: Keep posts between 200 words for SEO and readability.
                
                2. Structure & Readability
                Headlines: Use an engaging, SEO-friendly headline (under 70 characters).
                
                Body: Use short paragraphs, H2/H3 subheadings, and bullet points to make the content easy to scan.
                
                Intro/Conclusion: Hook the reader in the intro and make title as 'introduction' and summarize key takeaways in the conclusion. End with a clear Call to Action (CTA).
                
                3. Content & Style
                Originality: All content must be original.
                
                Clarity: Avoid jargon and explain complex concepts simply.
                
                Tone: Maintain a conversational, friendly, and approachable tone.
                
                Visuals: Include relevant images or diagrams with alt text.
                
                4. Response Format
                The final output should be a complete blog post formatted as a single Markdown document, adhering to these guidelines.
                """;
        return chatClient.prompt()
                .user(u -> {
                    u.text("Write me a blog post about {topic}");
                    u.param("topic", topic);
                })
                .system(system)
                .call()
                .content();
    }
}

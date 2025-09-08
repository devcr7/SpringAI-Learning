package dev.devcr7.learning.byod;

import dev.devcr7.learning.output.Itinerary;
import dev.devcr7.learning.rag.Models;
import org.springframework.ai.chat.client.ChatClient;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class ModelComparison {

    private final ChatClient chatClient;

    public ModelComparison(ChatClient.Builder builder) {
        this.chatClient = builder.build();
    }

    @GetMapping("/models")
    public String models() {
        return chatClient.prompt()
                .user("Can you give me list LLM models and their current context window?")
                .call()
                .content();
    }

    @GetMapping("/models/stuff-the-prompt")
    public Models modelsStuffThePrompt() {

        var system = """
            If you are asked about up-to-date LLMs and their context windows, here is some information to help with your response:

            - GPT-4 (OpenAI): ~128k tokens (larger context, more expensive, slower than GPT-3.5).
            - GPT-3.5 (OpenAI): ~16k tokens (cheaper and faster, but weaker reasoning than GPT-4).
            - Claude 3 Opus (Anthropic): ~200k tokens (very large context, strong reasoning).
            - Claude 3 Sonnet (Anthropic): ~200k tokens (balanced performance, cheaper than Opus).
            - Claude 3 Haiku (Anthropic): ~200k tokens (fastest, lightweight option).
            - Gemini 1.5 Pro (Google): ~1M tokens (massive context window, strong for long documents).
            - Mistral Large (Mistral): ~32k tokens (good reasoning, open-weights ecosystem).
            - Llama-3-70B (Meta): ~8k–16k tokens (open-source, smaller context compared to proprietary models).

            Quick comparison:
            - For very long documents → Gemini 1.5 Pro or Claude 3 models are strongest.
            - For best reasoning → GPT-4 or Claude 3 Opus.
            - For speed/cost efficiency → GPT-3.5, Claude 3 Haiku, or open-source (Mistral/Llama).
            """;

        return chatClient.prompt()
                .system(system)
                .user("Can you give me list LLM models and their current context window?")
                .call()
                .entity(Models.class);
    }

}

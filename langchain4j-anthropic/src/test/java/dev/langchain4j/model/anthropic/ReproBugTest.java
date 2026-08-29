package dev.langchain4j.model.anthropic;

import dev.langchain4j.model.output.TokenUsage;
import org.junit.jupiter.api.Test;

class ReproBugTest {

    @Test
    void reproduce_class_cast_exception() {
        AnthropicChatResponseMetadata metadata = AnthropicChatResponseMetadata.builder()
                .id("id-1")
                .modelName("model-1")
                .tokenUsage(new TokenUsage(1, 2, 3))
                .build();

        System.out.println(metadata.tokenUsage()); // should throw ClassCastException here
    }
}

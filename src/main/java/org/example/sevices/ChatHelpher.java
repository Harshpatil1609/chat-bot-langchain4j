package org.example.sevices;

import dev.langchain4j.internal.JsonParsingUtils;
import dev.langchain4j.model.chat.ChatModel;
import dev.langchain4j.model.openai.OpenAiChatModel;

public class ChatHelpher {
    public static String getResponse(String msg)
    {
        String key = System.getenv("GROQ_API_KEY");

        if (key == null || key.isBlank()) {
            throw new RuntimeException("Groq API Key not found!");
        }

        ChatModel chatModel = OpenAiChatModel.builder()
                .apiKey(key)
                .modelName("openai/gpt-oss-120b")
                .baseUrl("https://api.groq.com/openai/v1")
                .temperature(0.7)
                .build();

        String response = chatModel.chat(msg);

        return response;
    }
}

package org.example.sevices;

import dev.langchain4j.data.message.ImageContent;
import dev.langchain4j.data.message.TextContent;
import dev.langchain4j.data.message.UserMessage;
import dev.langchain4j.internal.JsonParsingUtils;
import dev.langchain4j.model.chat.ChatModel;
import dev.langchain4j.model.chat.response.ChatResponse;
import dev.langchain4j.model.openai.OpenAiChatModel;
import dev.langchain4j.service.AiServices;

import java.awt.*;
import java.nio.file.Path;

public class ChatHelpher {
    public static String getResponse(String msg)
    {
        String key = System.getenv("GROQ_API_KEY");

        if (key == null || key.isBlank()) {
            throw new RuntimeException("Groq API Key not found!");
        }

        ChatModel chatModel = OpenAiChatModel.builder()
                .apiKey(key)
                .modelName("qwen/qwen3.8-27b")
                .baseUrl("https://api.groq.com/openai/v1")
                .temperature(0.7)
                .build();

//        Path imagePath=Path.of("C:\\Users\\HP\\Pictures\\Camera Roll\\New folder\\WIN_20220529_14_20_24_Pro.jpg");
//
//        ImageContent imageContent=ImageContent.from(
//                imagePath,
//                "image/jpeg"
//        );


//        UserMessage userMessage = UserMessage.from(
//                TextContent.from(msg),
//                imageContent
//        );


        BotAssistant botAssistant= AiServices.create(BotAssistant.class,chatModel);

        return botAssistant.getResponse(msg);
    }
}

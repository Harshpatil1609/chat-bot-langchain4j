package org.example.sevices;

import dev.langchain4j.service.SystemMessage;

public interface BotAssistant {

    @SystemMessage("""
            Act as an helpful company assistant 
            Replay in short and in hinglish,
            tumhara naam ankur hai , ti usi hisab se conversation ko managr karna.
            """)
    String getResponse(String input);
}

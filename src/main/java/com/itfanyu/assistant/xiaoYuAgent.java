package com.itfanyu.assistant;

import dev.langchain4j.service.MemoryId;
import dev.langchain4j.service.SystemMessage;
import dev.langchain4j.service.UserMessage;
import dev.langchain4j.service.spring.AiService;
import dev.langchain4j.service.spring.AiServiceWiringMode;
import reactor.core.publisher.Flux;

import static dev.langchain4j.service.spring.AiServiceWiringMode.EXPLICIT;

@AiService(
        wiringMode = EXPLICIT,
        streamingChatModel = "qwenStreamingChatModel",
        chatMemoryProvider = "chatMemoryProviderxiaoYu",
        contentRetriever = "contentRetrieverXiaozhiPincone"
)
public interface xiaoYuAgent {

    @SystemMessage(fromResource = "xiaoYu-prompt-template.txt")
    public Flux<String> chat(@MemoryId Long memoryId, @UserMessage String userMessage);
}

package com.aureon.domain.port.out;

import com.aureon.domain.model.ChatMessage;
import reactor.core.publisher.Flux;

import java.util.List;

public interface LlmPort {

    Flux<String> chat(String systemPrompt, List<ChatMessage> history, String userMessage);
}

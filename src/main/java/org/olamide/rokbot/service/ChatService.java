package org.olamide.rokbot.service;

import org.olamide.rokbot.dto.requests.ChatRequest;
import org.olamide.rokbot.dto.responses.ChatResponse;

public interface ChatService {
    ChatResponse sendMessage(ChatRequest request);
}

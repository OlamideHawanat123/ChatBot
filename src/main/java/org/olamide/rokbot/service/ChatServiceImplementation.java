package org.olamide.rokbot.service;

import org.olamide.rokbot.dto.requests.ChatRequest;
import org.olamide.rokbot.dto.responses.ChatResponse;
import org.springframework.stereotype.Service;

@Service
public class ChatServiceImplementation implements ChatService {
    @Override
    public ChatResponse sendMessage(ChatRequest request) {
        return null;
    }
}


package org.olamide.rokbot.dto.requests;

import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class ChatRequest {
    private String message;
    private String userId;
}

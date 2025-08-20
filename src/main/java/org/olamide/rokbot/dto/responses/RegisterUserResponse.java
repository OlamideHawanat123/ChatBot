package org.olamide.rokbot.dto.responses;

import lombok.Getter;
import lombok.Setter;

import java.time.Instant;
import java.time.LocalDateTime;

@Getter
@Setter
public class RegisterUserResponse {
    private String id;
    private String firstName;
    private String email;
    private Instant createdAt;
    private String message;
}

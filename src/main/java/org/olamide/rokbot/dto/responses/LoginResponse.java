package org.olamide.rokbot.dto.responses;

import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class LoginResponse {
    private String token;
    private String message;

    public LoginResponse(String message, String token) {
        this.message = message;
        this.token = token;
    }
}

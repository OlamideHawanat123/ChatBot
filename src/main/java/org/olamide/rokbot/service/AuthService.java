package org.olamide.rokbot.service;

import org.olamide.rokbot.dto.requests.LoginRequest;
import org.olamide.rokbot.dto.requests.RegisterUserRequest;
import org.olamide.rokbot.dto.responses.LoginResponse;
import org.olamide.rokbot.dto.responses.RegisterUserResponse;

public interface AuthService {
    RegisterUserResponse register(RegisterUserRequest request);

    LoginResponse login(LoginRequest request);
}

package org.olamide.rokbot.Utils;

import org.olamide.rokbot.dto.requests.RegisterUserRequest;
import org.olamide.rokbot.dto.responses.RegisterUserResponse;
import org.olamide.rokbot.model.data.User;
import org.springframework.security.crypto.password.PasswordEncoder;

import static java.time.LocalDateTime.now;

public class Mapper {

    public static User mapRequestToUser(RegisterUserRequest registerUserRequest, PasswordEncoder passwordEncoder) {
        User user = new User();
        user.setFirstName(registerUserRequest.getFirstName());
        user.setLastName(registerUserRequest.getLastName());
        user.setEmail(registerUserRequest.getEmail().trim().toLowerCase());
        user.setPassword(passwordEncoder.encode(registerUserRequest.getPassword()));
        user.setCreatedAt(now());
        return user;
    }

    public static RegisterUserResponse mapUserToResponse(User user) {
        RegisterUserResponse response = new RegisterUserResponse();
        response.setFirstName(user.getFirstName());
        response.setLastName(user.getLastName());
        response.setId(user.getId());
        response.setEmail(user.getEmail());
        response.setCreatedAt(user.getCreatedAt());
        response.setMessage("Account registered successfully!");
        return response;
    }
}

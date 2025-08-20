package org.olamide.rokbot.Utils;

import org.olamide.rokbot.dto.requests.RegisterUserRequest;
import org.olamide.rokbot.dto.responses.RegisterUserResponse;
import org.olamide.rokbot.model.data.User;
import org.springframework.security.crypto.password.PasswordEncoder;
import java.time.Instant;

public class Mapper {

    public static User mapRequestToUser(RegisterUserRequest registerUserRequest, PasswordEncoder passwordEncoder) {
        User user = new User();
        user.setUserName(registerUserRequest.getUserName());
        user.setEmail(registerUserRequest.getEmail().trim().toLowerCase());
        user.setPassword(passwordEncoder.encode(registerUserRequest.getPassword()));
        user.setCreatedAt(Instant.now());
        return user;
    }


    public static RegisterUserResponse mapUserToResponse(User user) {
        RegisterUserResponse response = new RegisterUserResponse();
        response.setFirstName(user.getUserName());
        response.setId(user.getId());
        response.setEmail(user.getEmail());
        response.setCreatedAt(user.getCreatedAt());
        response.setMessage("Account registered successfully!");
        return response;
    }


}

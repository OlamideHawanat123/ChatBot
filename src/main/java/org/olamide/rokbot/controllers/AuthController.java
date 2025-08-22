package org.olamide.rokbot.controllers;

import org.olamide.rokbot.dto.requests.LoginRequest;
import org.olamide.rokbot.dto.requests.RegisterUserRequest;
import org.olamide.rokbot.dto.responses.ApiResponse;
import org.olamide.rokbot.dto.responses.LoginResponse;
import org.olamide.rokbot.dto.responses.RegisterUserResponse;
import org.olamide.rokbot.model.data.User;
import org.olamide.rokbot.service.AuthService;
import org.olamide.rokbot.service.JwtService;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.core.annotation.AuthenticationPrincipal;
import org.springframework.security.oauth2.core.user.OAuth2User;
import org.springframework.web.bind.annotation.*;
import java.util.Map;

@RestController
@RequestMapping("/api/users")
public class AuthController {

    private final JwtService jwtService;
    private final AuthService authService;

    public AuthController(JwtService jwtService, AuthService authService) {
        this.jwtService = jwtService;
        this.authService = authService;
    }

    @PostMapping("/register")
    public ResponseEntity<?> registerUser(@RequestBody RegisterUserRequest request) {
        try {
            RegisterUserResponse response = authService.register(request);
            return new ResponseEntity<>(new ApiResponse(true, response), HttpStatus.CREATED);
        } catch (Exception e) {
            return new ResponseEntity<>(new ApiResponse(false, e.getMessage()), HttpStatus.BAD_REQUEST);
        }
    }

    @PostMapping("/login")
    public ResponseEntity<?> login(@RequestBody LoginRequest request) {
        try {
            LoginResponse response = authService.login(request);
            return new ResponseEntity<>(new ApiResponse(true, response), HttpStatus.CREATED);
        } catch (Exception e) {
            return new ResponseEntity<>(new ApiResponse(false, e.getMessage()), HttpStatus.BAD_REQUEST);
        }
    }

    @GetMapping("/google/success")
    public ResponseEntity<Map<String, String>> googleLoginSuccess(
            @AuthenticationPrincipal OAuth2User oAuth2User) {

        String email = oAuth2User.getAttribute("email");
        String name = oAuth2User.getAttribute("name");


        User user = authService.findOrCreateUser(email, name);


        String jwt = jwtService.generateToken(email);

        return ResponseEntity.ok(Map.of("token", jwt));

    }
}


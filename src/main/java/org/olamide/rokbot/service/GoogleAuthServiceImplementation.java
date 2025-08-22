package org.olamide.rokbot.service;

import org.olamide.rokbot.dto.requests.OAuthRequest;
import org.olamide.rokbot.dto.responses.LoginResponse;
import org.springframework.stereotype.Service;

@Service
public class GoogleAuthServiceImplementation implements GoogleOAuthService{
    @Override
    public LoginResponse verifyGoogleToken(OAuthRequest request) {
        return null;
    }
}

package org.olamide.rokbot.service;

import org.olamide.rokbot.dto.requests.OAuthRequest;
import org.olamide.rokbot.dto.responses.LoginResponse;

public interface GoogleOAuthService {
    LoginResponse verifyGoogleToken(OAuthRequest request);
}

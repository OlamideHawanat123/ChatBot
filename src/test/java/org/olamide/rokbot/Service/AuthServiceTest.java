package org.olamide.rokbot.Service;

import org.junit.jupiter.api.Test;
import org.olamide.rokbot.Exceptions.EmailExistException;
import org.olamide.rokbot.Exceptions.EmptyDetailsException;
import org.olamide.rokbot.Exceptions.PasswordSizeException;
import org.olamide.rokbot.dto.requests.LoginRequest;
import org.olamide.rokbot.dto.requests.OAuthRequest;
import org.olamide.rokbot.dto.requests.RegisterUserRequest;
import org.olamide.rokbot.dto.responses.LoginResponse;
import org.olamide.rokbot.dto.responses.RegisterUserResponse;
import org.olamide.rokbot.service.AuthService;
import org.olamide.rokbot.service.GoogleOAuthService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import static org.junit.jupiter.api.Assertions.*;

@SpringBootTest
public class AuthServiceTest {

    @Autowired
    private AuthService authService;

    @Autowired
    private GoogleOAuthService googleService;

    @Test
    public void testThatUserCanRegister(){
        RegisterUserRequest request = new RegisterUserRequest();
        request.setEmail("raheemhawanat@gmail.com");
        request.setPassword("RaheemOlamide");
        request.setUserName("Hawanah");
        RegisterUserResponse response = authService.register(request);

        assertNotNull(response);
        assertEquals("Hawanah", response.getFirstName());
        assertEquals("Account registered successfully!", response.getMessage());
    }

    @Test
    public void testThatUserCannotUseDuplicateEmail(){
        RegisterUserRequest request = new RegisterUserRequest();
        request.setEmail("raheemhawanat@gmail.com");
        request.setPassword("Olamide");
        request.setUserName("Hawanah");
        assertThrows(EmailExistException.class, () -> {
            authService.register(request);
        });
    }

    @Test
    public void testThatUserCannotRegisterWithoutUserName(){
        RegisterUserRequest request = new RegisterUserRequest();
        request.setEmail("raheemhawaat@gmail.com");
        request.setPassword("Olamide");
        request.setUserName("");
        assertThrows(EmptyDetailsException.class, () -> {
            authService.register(request);
        });
    }


    @Test
    public void testThatUserCannotRegisterWithoutEmail(){
        RegisterUserRequest request = new RegisterUserRequest();
        request.setEmail("");
        request.setPassword("Olamide");
        request.setUserName("Hawanah");
        assertThrows(EmptyDetailsException.class, () -> {
            authService.register(request);
        });
    }

    @Test
    public void testThatUserCannotRegisterWithoutPassword(){
        RegisterUserRequest request = new RegisterUserRequest();
        request.setEmail("raheemhawaat@gmail.com");
        request.setPassword("");
        request.setUserName("Hawanah");
        assertThrows(EmptyDetailsException.class, () -> {
            authService.register(request);
        });
    }

    @Test
    public void testThatUserCannotRegisterWithPasswordWithSizeLesstThan8(){
        RegisterUserRequest request = new RegisterUserRequest();
        request.setEmail("rahimhawaat@gmail.com");
        request.setPassword("olamid");
        request.setUserName("Hawanah");
        assertThrows(PasswordSizeException.class, () -> {
            authService.register(request);
        });
    }

    @Test
    public void testThatUserCannotRegisterWithPasswordWithSizeMoreThan16(){
        RegisterUserRequest request = new RegisterUserRequest();
        request.setEmail("rahimhawaat@gmail.com");
        request.setPassword("olamidhbdfdvddychjjljiojhgfgffcfgd");
        request.setUserName("Hawanah");
        assertThrows(PasswordSizeException.class, () -> {
            authService.register(request);
        });
    }

    @Test
    public void testThatUserCanLoginWithCorrectDetails(){
        LoginRequest request = new LoginRequest();
        request.setEmail("raheemhawanat@gmail.com");
        request.setPassword("RaheemOlamide");

        LoginResponse response = authService.login(request);

        assertEquals("Login successful", response.getMessage());
    }

    @Test
    public void testThatUserCanLoginWithGoogleDetails(){
        OAuthRequest request = new OAuthRequest();
        request.setToken("XYZ5875895335HRNDWFXEIMHREDYGEKTHRTYNTNWEFTNFEXTENGYQOHXUIECYGUNRGRNETFGUIWKSYRGND564876");
        LoginResponse response = googleService.verifyGoogleToken(request);
        assertNotNull(response);
        assertEquals("Login successful", response.getMessage());
    }
}

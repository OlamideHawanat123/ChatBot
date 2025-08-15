package org.olamide.rokbot.Service;

import org.junit.jupiter.api.Test;
import org.olamide.rokbot.Exceptions.EmailExistException;
import org.olamide.rokbot.Exceptions.EmptyDetailsException;
import org.olamide.rokbot.Exceptions.PasswordSizeException;
import org.olamide.rokbot.dto.requests.LoginRequest;
import org.olamide.rokbot.dto.requests.RegisterUserRequest;
import org.olamide.rokbot.dto.responses.LoginResponse;
import org.olamide.rokbot.dto.responses.RegisterUserResponse;
import org.olamide.rokbot.service.AuthService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;

import static org.junit.jupiter.api.Assertions.*;


@SpringBootTest
public class AuthServiceTest {

    @Autowired
    private AuthService authService;

    @Test
    public void testThatUserCanRegister(){
        RegisterUserRequest request = new RegisterUserRequest();
        request.setEmail("raheemhawanat@gmail.com");
        request.setPassword("RaheemOlamide");
        request.setFirstName("Hawanah");
        request.setLastName("Temitope");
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
        request.setFirstName("Hawanah");
        request.setLastName("Temitope");
        assertThrows(EmailExistException.class, () -> {
            authService.register(request);
        });
    }

    @Test
    public void testThatUserCannotRegisterWithoutFirstName(){
        RegisterUserRequest request = new RegisterUserRequest();
        request.setEmail("raheemhawaat@gmail.com");
        request.setPassword("Olamide");
        request.setFirstName("");
        request.setLastName("Temitope");
        assertThrows(EmptyDetailsException.class, () -> {
            authService.register(request);
        });
    }

    @Test
    public void testThatUserCannotRegisterWithoutLastName(){
        RegisterUserRequest request = new RegisterUserRequest();
        request.setEmail("raheemhawaat@gmail.com");
        request.setPassword("Olamide");
        request.setFirstName("Hawanah");
        request.setLastName("");
        assertThrows(EmptyDetailsException.class, () -> {
            authService.register(request);
        });
    }

    @Test
    public void testThatUserCannotRegisterWithoutEmail(){
        RegisterUserRequest request = new RegisterUserRequest();
        request.setEmail("");
        request.setPassword("Olamide");
        request.setFirstName("Hawanah");
        request.setLastName("Temitope");
        assertThrows(EmptyDetailsException.class, () -> {
            authService.register(request);
        });
    }

    @Test
    public void testThatUserCannotRegisterWithoutPassword(){
        RegisterUserRequest request = new RegisterUserRequest();
        request.setEmail("raheemhawaat@gmail.com");
        request.setPassword("");
        request.setFirstName("Hawanah");
        request.setLastName("Temitope");
        assertThrows(EmptyDetailsException.class, () -> {
            authService.register(request);
        });
    }

    @Test
    public void testThatUserCannotRegisterWithPasswordWithSizeLesstThan8(){
        RegisterUserRequest request = new RegisterUserRequest();
        request.setEmail("rahimhawaat@gmail.com");
        request.setPassword("olamid");
        request.setFirstName("Hawanah");
        request.setLastName("Temitope");
        assertThrows(PasswordSizeException.class, () -> {
            authService.register(request);
        });
    }

    @Test
    public void testThatUserCannotRegisterWithPasswordWithSizeMoreThan16(){
        RegisterUserRequest request = new RegisterUserRequest();
        request.setEmail("rahimhawaat@gmail.com");
        request.setPassword("olamidhbdfdvddychjjljiojhgfgffcfgd");
        request.setFirstName("Hawanah");
        request.setLastName("Temitope");
        assertThrows(PasswordSizeException.class, () -> {
            authService.register(request);
        });
    }

    @Test
    public void testThatUserCanLogin(){
        LoginRequest request = new LoginRequest();
        request.setEmail("raheemhawanat@gmail.com");
        request.setPassword("RaheemOlamide");

        LoginResponse response = authService.login(request);

        assertEquals("Login successful", response.getMessage());
    }
}

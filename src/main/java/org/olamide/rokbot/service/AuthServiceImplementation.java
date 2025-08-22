package org.olamide.rokbot.service;

import org.olamide.rokbot.Exceptions.EmailExistException;
import org.olamide.rokbot.Exceptions.EmptyDetailsException;
import org.olamide.rokbot.Utils.Mapper;
import org.olamide.rokbot.Utils.Validations;
import org.olamide.rokbot.dto.requests.LoginRequest;
import org.olamide.rokbot.dto.requests.RegisterUserRequest;
import org.olamide.rokbot.dto.responses.LoginResponse;
import org.olamide.rokbot.dto.responses.RegisterUserResponse;
import org.olamide.rokbot.model.data.User;
import org.olamide.rokbot.model.repository.UserRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.core.userdetails.UsernameNotFoundException;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

@Service
public class AuthServiceImplementation implements AuthService{
    @Autowired
    private PasswordEncoder passwordEncoder;

    @Autowired
    private UserRepository userRepo;

    @Autowired
    private Validations validations;

    @Autowired
    private JwtService jwtService;


    @Override
    public RegisterUserResponse register(RegisterUserRequest request) {
        if(validations.existEmail(request.getEmail())) throw new EmailExistException("Email already exist!");
        if(validations.emptyDetails(request.getUserName(), request.getEmail(), request.getPassword())) throw new EmptyDetailsException("Empty detail is required");
        validations.validatePassword(request.getPassword());
        User user = Mapper.mapRequestToUser(request, passwordEncoder);
        userRepo.save(user);

        return Mapper.mapUserToResponse(user);
    }

    @Override
    public LoginResponse login(LoginRequest request) {

        User user = userRepo.findUserByEmail(request.getEmail())
                .orElseThrow(() -> new RuntimeException("User not found"));
        if (!passwordEncoder.matches(request.getPassword(), user.getPassword())) {
            throw new RuntimeException("Invalid password");
        }

        String token = jwtService.generateToken(user.getEmail());
        return new LoginResponse("Login successful", token);
    }


    @Override
    public User findOrCreateUser(String email, String name) {
        return userRepo.findUserByEmail(email)
                .orElseGet(() -> {
                    User newUser = new User();
                    newUser.setEmail(email);
                    newUser.setUserName(name);
                    return userRepo.save(newUser);
                });
    }

    @Override
    public User loadUserByEmail(String email) {
        return userRepo.findUserByEmail(email)
                .orElseThrow(() -> new UsernameNotFoundException("User not found: " + email));
    }


}

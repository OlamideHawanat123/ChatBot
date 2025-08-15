package org.olamide.rokbot.Utils;

import org.olamide.rokbot.Exceptions.PasswordSizeException;
import org.olamide.rokbot.model.repository.UserRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;

@Component
public class Validations {
    @Autowired
    private UserRepository userRepo;
    public  boolean existEmail(String email) {
        return userRepo.existsByEmail(email);
    }

    public boolean emptyDetails(String firstName, String lastName, String email, String password){
        return firstName.isBlank() || lastName.isBlank() || email.isBlank() || password.isBlank();
    }

    public void validatePassword(String password){
        if(password.length() < 8 || password.length() > 16) throw new PasswordSizeException("password must be between length of 8 and 16");
    }
}

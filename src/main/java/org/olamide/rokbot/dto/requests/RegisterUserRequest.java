package org.olamide.rokbot.dto.requests;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;
import lombok.Getter;
import lombok.Setter;
import org.hibernate.validator.constraints.UniqueElements;
import org.springframework.data.mongodb.core.index.Indexed;

@Getter
@Setter
public class RegisterUserRequest {
    @NotBlank(message = "First name cannot be blank")
    private String firstName;

    @NotBlank(message = "Last name cannot be blank")
    private String lastName;

    @Indexed(unique = true)
    private String email;

    @NotBlank(message = "Password is required ")
    @Size(min = 4, max = 16, message="password must be at least 4 characters and less than 16")
    private String password;
}

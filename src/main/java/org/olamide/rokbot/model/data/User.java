package org.olamide.rokbot.model.data;

import com.fasterxml.jackson.annotation.JsonIgnore;
import lombok.Getter;
import lombok.Setter;
import org.springframework.data.annotation.Id;
import org.springframework.data.mongodb.core.mapping.Document;

import java.time.Instant;

@Getter
@Setter
@Document(collection = "User")
public class User {
    @Id
    @JsonIgnore
    private String id;
    private String userName;
    private String email;
    @JsonIgnore
    private String password;
    private Instant createdAt;
}

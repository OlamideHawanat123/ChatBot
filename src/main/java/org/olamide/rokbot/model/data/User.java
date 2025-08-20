package org.olamide.rokbot.model.data;

import lombok.Getter;
import lombok.Setter;

import java.time.Instant;

@Getter
@Setter
public class User {
    private String id;
    private String userName;
    private String email;
    private String password;
    private Instant createdAt;
}

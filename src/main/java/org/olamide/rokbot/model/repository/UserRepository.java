package org.olamide.rokbot.model.repository;

import org.olamide.rokbot.model.data.User;
import org.springframework.data.mongodb.repository.MongoRepository;

import java.util.Optional;


public interface UserRepository extends MongoRepository<User, String> {
    boolean existsByEmail(String email);


    Optional<User> findUserByEmail(String email);
}

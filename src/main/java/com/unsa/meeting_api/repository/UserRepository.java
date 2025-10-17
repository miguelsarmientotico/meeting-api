package com.unsa.meeting_api.repository;

import com.unsa.meeting_api.model.Assistance;
import com.unsa.meeting_api.model.Meeting;
import com.unsa.meeting_api.model.User;
import org.springframework.data.mongodb.repository.MongoRepository;
import org.springframework.data.mongodb.repository.Query;

import java.util.List;

public interface UserRepository extends MongoRepository<User, String> {
    @Query("{ 'user_id' : ?0 }")
    User findUserById(Long id);
    @Query("{ 'email' : ?0 }")
    User findUserByEmail(String email);
}

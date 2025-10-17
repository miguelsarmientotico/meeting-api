package com.unsa.meeting_api.repository;

import com.unsa.meeting_api.model.Assistance;
import org.springframework.data.mongodb.repository.MongoRepository;
import org.springframework.data.mongodb.repository.Query;

import java.util.List;

public interface AssistanceRepository extends MongoRepository<Assistance, String> {
    @Query("{ 'meeting_id' : ?0 }")
    List<Assistance> findAssitanceByIdMeeting(String meetingId);
    @Query("{ 'userId' : ?0 }")
    List<Assistance> findAssitanceById(Long userId);



}

package com.unsa.meeting_api.repository;

import com.unsa.meeting_api.model.Assistance;
import com.unsa.meeting_api.model.Meeting;
import org.springframework.data.domain.Sort;
import org.springframework.data.mongodb.repository.MongoRepository;
import org.springframework.data.mongodb.repository.Query;

import java.util.Date;
import java.util.List;
import java.util.Optional;

public interface MeetingRepository extends MongoRepository<Meeting, String> {

    @Query("{}")
    List<Meeting> findAllOrderByDateDesc(Sort sort);

    @Query("{ 'qr' : ?0 }")
    Optional<Meeting> findByIdCodMeeting(String id);

    @Query("{ 'date' : { $gte: ?0, $lt: ?1 } }")
    List<Meeting> findAllByYear(Date start, Date end);
}

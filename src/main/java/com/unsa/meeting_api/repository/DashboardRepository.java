package com.unsa.meeting_api.repository;

import com.unsa.meeting_api.model.Assistance;
import org.springframework.data.mongodb.repository.Query;

import java.util.List;

public interface DashboardRepository   {
    @Query("{ 'meeting_id' : ?0 }")
    List<Assistance> findAssitanceByIdMeeting(String meetingId);

}

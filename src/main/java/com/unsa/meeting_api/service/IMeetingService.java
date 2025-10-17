package com.unsa.meeting_api.service;

import com.unsa.meeting_api.dto.MeetingCalendarDTO;
import com.unsa.meeting_api.dto.MeetingDTO;
import com.unsa.meeting_api.model.Meeting;

import java.util.List;
import java.util.Optional;

public interface IMeetingService {
    MeetingDTO saveMeeting(Meeting meeting);
    List<Meeting> findAllMeeting();
    Meeting findByIdMeeting(String id);
    Meeting updateMeeting(Meeting meeting, String id);
    Meeting findByIdCodMeeting(String id);
    void deleteMeeting(String id);
    List<MeetingCalendarDTO> findAllMeetingCalendar();
    List<Meeting> findAllOrderByDateDesc();

}

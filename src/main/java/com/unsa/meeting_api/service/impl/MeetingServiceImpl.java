package com.unsa.meeting_api.service.impl;

import com.unsa.meeting_api.dto.MeetingCalendarDTO;
import com.unsa.meeting_api.dto.MeetingDTO;
import com.unsa.meeting_api.model.Assistance;
import com.unsa.meeting_api.model.Meeting;
import com.unsa.meeting_api.repository.AssistanceRepository;
import com.unsa.meeting_api.repository.MeetingRepository;
import com.unsa.meeting_api.service.IAssistanceService;
import com.unsa.meeting_api.service.IMeetingService;
import com.unsa.meeting_api.utils.RandomStringGenerator;
import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.Sort;
import org.springframework.data.mongodb.core.aggregation.ArrayOperators;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.Optional;

@Service
@RequiredArgsConstructor
public class MeetingServiceImpl implements IMeetingService {
    private final MeetingRepository meetingRepository;

    @Override
    @Transactional(readOnly = true)
    public List<Meeting> findAllMeeting() {
        return meetingRepository.findAll();
    }

    @Override
    @Transactional(readOnly = true)
    public Meeting findByIdMeeting(String id) {
        Optional<Meeting> meeting = meetingRepository.findById(id);
        return meeting.isPresent() ? meeting.get() : null;
    }

    @Override
    public MeetingDTO saveMeeting(Meeting meeting) {
        String valor = RandomStringGenerator.generateRandomCode();
        meeting.setQr(valor);
        meetingRepository.save(meeting);
        MeetingDTO meetingDTO = new MeetingDTO();
        meetingDTO.setId(meeting.getId());
        meetingDTO.setQr(meeting.getQr());
        return meetingDTO;
    }

    @Override
    public Meeting updateMeeting(Meeting meeting, String id) {
        Optional<Meeting> meetingOptional = meetingRepository.findById(id);
        if(meetingOptional.isPresent()){
            Meeting meeting1 = meetingOptional.get();
            meeting1.setTitle(meeting.getTitle());
            meeting1.setDescription(meeting.getDescription());
            meeting1.setDate(meeting.getDate());
            meeting1.setInvited(meeting.getInvited());
            meeting1.setTime(meeting.getTime());
            meetingRepository.save(meeting1);
            return meeting1;
        }
        return null;
    }

    @Override
    public Meeting findByIdCodMeeting(String id) {
        Optional<Meeting> meeting = meetingRepository.findByIdCodMeeting(id);
        return meeting.isPresent()? meeting.get():null;
    }


    @Override
    public void deleteMeeting(String id) {
        meetingRepository.deleteById(id);
    }

    @Override
    public List<MeetingCalendarDTO> findAllMeetingCalendar() {
        List<Meeting> meetings =  meetingRepository.findAll();
        return List.of();
    }

    @Override
    public List<Meeting> findAllOrderByDateDesc() {
        return meetingRepository.findAllOrderByDateDesc(Sort.by(Sort.Direction.DESC, "date"));
    }


}

package com.unsa.meeting_api.service.impl;

import com.unsa.meeting_api.model.Assistance;
import com.unsa.meeting_api.model.Meeting;
import com.unsa.meeting_api.repository.AssistanceRepository;
import com.unsa.meeting_api.repository.MeetingRepository;
import com.unsa.meeting_api.repository.UserRepository;
import com.unsa.meeting_api.service.IDashboardService;
import lombok.RequiredArgsConstructor;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.Calendar;
import java.util.Date;
import java.util.List;
import java.util.stream.Collectors;

@Service
@RequiredArgsConstructor
public class DashboardServiceImpl implements IDashboardService {

    @Autowired
    private final MeetingRepository meetingRepository;
    @Autowired
    private final AssistanceRepository assistanceRepository;

    @Override
    public int[] countMeetingByMonth() {
        int[] meetingsPerMonth = new int[12];
        Calendar cal = Calendar.getInstance();
        int currentYear = cal.get(Calendar.YEAR);

        cal.set(currentYear, Calendar.JANUARY, 1, 0, 0, 0);
        Date startOfYear = cal.getTime();

        cal.set(currentYear + 1, Calendar.JANUARY, 1, 0, 0, 0);
        Date endOfYear = cal.getTime();

        List<Meeting> meetings = meetingRepository.findAllByYear(startOfYear, endOfYear);

        for (Meeting meeting : meetings) {
            cal.setTime(meeting.getDate());
            int month = cal.get(Calendar.MONTH);
            meetingsPerMonth[month]++;
        }

        return meetingsPerMonth;
    }

    @Override
    public int[] countMeetingByMonthAssitance(Long userId) {
        int[] meetingsPerMonth = new int[12];
        Calendar cal = Calendar.getInstance();
        int currentYear = cal.get(Calendar.YEAR);

        cal.set(currentYear, Calendar.JANUARY, 1, 0, 0, 0);
        Date startOfYear = cal.getTime();

        cal.set(currentYear + 1, Calendar.JANUARY, 1, 0, 0, 0);
        Date endOfYear = cal.getTime();

        List<Assistance> userAssistances = assistanceRepository.findAssitanceById(userId);

        List<String> meetingIds = userAssistances.stream()
                .map(Assistance::getMeeting_id)
                .collect(Collectors.toList());


        List<Meeting> meetings = meetingRepository.findAllByYear(startOfYear, endOfYear)
                .stream()
                .filter(meeting -> meetingIds.contains(meeting.getId()))
                .collect(Collectors.toList());

        for (Meeting meeting : meetings) {
            cal.setTime(meeting.getDate());
            int month = cal.get(Calendar.MONTH);
            meetingsPerMonth[month]++;
        }

        return meetingsPerMonth;
    }
}

package com.unsa.meeting_api.service;

import com.unsa.meeting_api.model.Assistance;
import com.unsa.meeting_api.model.User;

import java.util.List;
import java.util.Optional;

public interface IDashboardService {
    int[] countMeetingByMonth();
    int[] countMeetingByMonthAssitance(Long id);
}

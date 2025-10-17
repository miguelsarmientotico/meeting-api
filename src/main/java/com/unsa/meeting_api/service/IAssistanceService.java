package com.unsa.meeting_api.service;

import com.unsa.meeting_api.model.Assistance;
import com.unsa.meeting_api.model.User;

import java.util.List;
import java.util.Optional;

public interface IAssistanceService {
    User saveAssistance(Assistance assistance);
    List<Assistance> findAllAssistances();
    Assistance findByIdAssistance(String id);
    Assistance updateAssistance(Assistance assistance, String id);
    List<Assistance>  finByiIdMeeting(String id);
    void deleteAssistance(String id);
}

package com.unsa.meeting_api.service.impl;

import com.unsa.meeting_api.model.Assistance;
import com.unsa.meeting_api.model.User;
import com.unsa.meeting_api.repository.AssistanceRepository;
import com.unsa.meeting_api.repository.UserRepository;
import com.unsa.meeting_api.service.IAssistanceService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.Optional;

@Service
@RequiredArgsConstructor
public class AssistanceServiceImpl implements IAssistanceService {
    private final AssistanceRepository assistanceRepository;
    private final UserRepository userRepository;

    @Override
    @Transactional(readOnly = true)
    public List<Assistance> findAllAssistances() {
        return assistanceRepository.findAll();
    }
    @Override
    @Transactional(readOnly = true)
    public Assistance findByIdAssistance(String id) {
        Optional<Assistance> assistance = assistanceRepository.findById(id);
        return assistance.isPresent() ? assistance.get() : null;
    }

    @Override
    public User saveAssistance(Assistance assistance) {
        Optional<User> usuario = Optional.ofNullable(userRepository.findUserById(assistance.getUserId()));
       if(usuario.isPresent()){
           assistanceRepository.save(assistance);
           return usuario.get();
       }else {
           return null;
       }
    }

    @Override
    public Assistance updateAssistance(Assistance assistance, String id) {
        return null;
    }

    @Override
    public List<Assistance> finByiIdMeeting(String meetingId) {
        return assistanceRepository.findAssitanceByIdMeeting(meetingId);
    }

    @Override
    public void deleteAssistance(String id) {
        assistanceRepository.deleteById(id);
    }
}

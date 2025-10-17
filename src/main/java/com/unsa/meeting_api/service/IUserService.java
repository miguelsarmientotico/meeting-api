package com.unsa.meeting_api.service;

import com.unsa.meeting_api.dto.MeetingDTO;
import com.unsa.meeting_api.model.Meeting;
import com.unsa.meeting_api.model.User;

import java.util.List;
import java.util.Optional;

public interface IUserService {
    User saveUser(User user);
    List<User> findAllUser();
    User findByIdUser(String id);
    List<User> findByDynamicCriteria(String name, String email, String paternalLastName, String maternalLastName);
    User findById(Long id);
    User findUserByEmail(String email);

   // Meeting updateMeeting(Meeting meeting, String id);
   // void deleteMeeting(String id);
}

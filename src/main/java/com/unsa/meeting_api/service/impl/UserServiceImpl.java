package com.unsa.meeting_api.service.impl;

import com.unsa.meeting_api.dto.MeetingDTO;
import com.unsa.meeting_api.model.Assistance;
import com.unsa.meeting_api.model.Meeting;
import com.unsa.meeting_api.model.User;
import com.unsa.meeting_api.repository.AssistanceRepository;
import com.unsa.meeting_api.repository.MeetingRepository;
import com.unsa.meeting_api.repository.UserRepository;
import com.unsa.meeting_api.service.IAssistanceService;
import com.unsa.meeting_api.service.IMeetingService;
import com.unsa.meeting_api.service.IUserService;
import com.unsa.meeting_api.utils.RandomStringGenerator;
import lombok.RequiredArgsConstructor;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.mongodb.core.MongoTemplate;
import org.springframework.data.mongodb.core.aggregation.ArrayOperators;
import org.springframework.data.mongodb.core.query.Criteria;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.data.mongodb.core.query.Query;
import java.util.List;
import java.util.Optional;

@Service
@RequiredArgsConstructor
public class UserServiceImpl implements IUserService {

    private final UserRepository userRepository;
    @Autowired
    private MongoTemplate mongoTemplate;

    @Override
    @Transactional(readOnly = true)
    public User saveUser(User user) {
        return userRepository.save(user);
    }

    @Override
    @Transactional(readOnly = true)
    public List<User> findAllUser() {
        return userRepository.findAll();
    }

    @Override
    public User findByIdUser(String id) {
        Optional<User> user = userRepository.findById(id);
        return user.isPresent() ? user.get() : null;
    }
   /* @Override
    public List<User> findByEmailName(String email , String name , String apepaterno , String apematerno) {
        List<User> users = userRepository.findByNameAndEmailAndPaternalLastNameAndMaternalLastName(email,name,apepaterno,apematerno);
        return users.isEmpty() ? null : users;
    }*/
    @Override
    public List<User> findByDynamicCriteria(String name, String email, String paternalLastName, String maternalLastName) {
        Query query = new Query();
        Criteria criteria = new Criteria();

        if (name != null && !name.isEmpty()) {
            criteria.and("name").regex(name, "i"); ;
        }
        if (email != null && !email.isEmpty()) {
            criteria.and("email").regex(email, "i");
        }
        if (paternalLastName != null && !paternalLastName.isEmpty()) {
            criteria.and("paternalLastName").is(paternalLastName);
        }
        if (maternalLastName != null && !maternalLastName.isEmpty()) {
            criteria.and("maternalLastName").is(maternalLastName);
        }

        query.addCriteria(criteria);
        return mongoTemplate.find(query, User.class);
    }

    @Override
    public User findById(Long id) {
        return  userRepository.findUserById(id);
    }

    @Override
    public User findUserByEmail(String email) {
        return userRepository.findUserByEmail(email);
    }
}

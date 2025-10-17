package com.unsa.meeting_api.controller;


import com.unsa.meeting_api.dto.UserRequestDTO;
import com.unsa.meeting_api.model.User;
import com.unsa.meeting_api.service.IUserService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequiredArgsConstructor
@RequestMapping("/api/user")
@CrossOrigin(origins = "http://localhost:4200")
public class UserController {

    private final IUserService service;


    @GetMapping("/findAll")
    public ResponseEntity<?> findAll(){
        return ResponseEntity.status(HttpStatus.OK).body(service.findAllUser());
    }

    @GetMapping("{id}")
    public ResponseEntity<?> findById(@PathVariable("id") String id){
        return ResponseEntity.status(HttpStatus.OK).body(service.findByIdUser(id));
    }
    @PostMapping("/save")
    public ResponseEntity<?> findAll(@RequestBody User user){
        return ResponseEntity.status(HttpStatus.CREATED).body(service.saveUser(user));
    }
    @PostMapping ("/search")
    public ResponseEntity<List<User>> getUsersByDynamicCriteria(@RequestBody UserRequestDTO userRequestDTO) {

        List<User> users = service.findByDynamicCriteria(userRequestDTO.getName(), userRequestDTO.getEmail(),userRequestDTO.getApellidoPaterno(), userRequestDTO.getApellidoMaterno());
        if (users.isEmpty()) {
            return ResponseEntity.noContent().build();
        }
        return ResponseEntity.ok(users);
    }
    @GetMapping("findByEmail/{email}")
    public ResponseEntity<?> findbyEmail(@PathVariable("email") String email){
        return ResponseEntity.status(HttpStatus.OK).body(service.findUserByEmail (email));
    }



}

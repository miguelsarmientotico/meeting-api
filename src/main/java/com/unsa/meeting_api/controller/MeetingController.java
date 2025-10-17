package com.unsa.meeting_api.controller;


import com.unsa.meeting_api.model.Assistance;
import com.unsa.meeting_api.model.Meeting;
import com.unsa.meeting_api.service.IAssistanceService;
import com.unsa.meeting_api.service.IMeetingService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
@RestController
@RequiredArgsConstructor
@RequestMapping("/api/meeting")
@CrossOrigin(origins = "http://localhost:4200")
public class MeetingController {

    private final IMeetingService service;

    @GetMapping("/findAllDesc")
    public ResponseEntity<?> findAllDesc(){
        return ResponseEntity.status(HttpStatus.OK).body(service.findAllOrderByDateDesc());
    }
    @GetMapping("/findAll")
    public ResponseEntity<?> findAll(){
        return ResponseEntity.status(HttpStatus.OK).body(service.findAllMeeting());
    }

    @GetMapping("{id}")
    public ResponseEntity<?> findById(@PathVariable("id") String id){
        return ResponseEntity.status(HttpStatus.OK).body(service.findByIdMeeting(id));
    }

    @PostMapping("/save")
    public ResponseEntity<?> save(@RequestBody Meeting meeting){
        return ResponseEntity.status(HttpStatus.CREATED).body(service.saveMeeting(meeting));
    }

    @GetMapping("/delete/{id}")
    public ResponseEntity<?> delete(@PathVariable("id") String id){
        service.deleteMeeting(id);
        return new ResponseEntity<>("Resource deleted", HttpStatus.ACCEPTED);
    }
   @PutMapping("/update/{id}")
    public ResponseEntity<?> updateMeeting(@PathVariable("id") String id , @RequestBody Meeting meeting){
        return ResponseEntity.status(HttpStatus.OK).body(service.updateMeeting(meeting,id));
    }
    @GetMapping("/findCod/{id}")
    public ResponseEntity<?> findAllCod(@PathVariable("id") String id){
        return ResponseEntity.status(HttpStatus.OK).body(service.findByIdCodMeeting(id));
    }

}

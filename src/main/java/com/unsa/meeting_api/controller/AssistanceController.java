package com.unsa.meeting_api.controller;

import com.unsa.meeting_api.model.Assistance;
import com.unsa.meeting_api.service.IAssistanceService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequiredArgsConstructor
@RequestMapping("/api/assistance")
@CrossOrigin(origins = "http://localhost:4200")
public class AssistanceController {

    private final IAssistanceService service;

    @GetMapping("/findAll")
    public ResponseEntity<?> findAll(){
        return ResponseEntity.status(HttpStatus.OK).body(service.findAllAssistances());
    }

    @GetMapping("{id}")
    public ResponseEntity<?> findById(@PathVariable("id") String id){
        return ResponseEntity.status(HttpStatus.OK).body(service.findByIdAssistance(id));
    }

    @PostMapping  ("/save")
    public ResponseEntity<?> save(@RequestBody Assistance assistance){
        return ResponseEntity.status(HttpStatus.CREATED).body(service.saveAssistance(assistance));
    }

    @GetMapping("/delete/{id}")
    public ResponseEntity<?> delete(@PathVariable("id") String id){
        service.deleteAssistance(id);
        return new ResponseEntity<>("Resource deleted", HttpStatus.ACCEPTED);
    }
    @GetMapping("/findidmeeting/{idMeeting}")
    public ResponseEntity<?> findByIdMeeting(@PathVariable("idMeeting") String idMeeting){
        return ResponseEntity.status(HttpStatus.OK).body(service.finByiIdMeeting(idMeeting));
    }

}

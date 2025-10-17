package com.unsa.meeting_api.controller;

import com.unsa.meeting_api.service.IAssistanceService;
import com.unsa.meeting_api.service.IDashboardService;
import com.unsa.meeting_api.service.IMeetingService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequiredArgsConstructor
@RequestMapping("/api/dashboard")
@CrossOrigin(origins = "http://localhost:4200")
public class DashboardController {


    private final IDashboardService service;
    @GetMapping("/counMonthMeeting")
    public ResponseEntity<?> findAll(){
        return ResponseEntity.status(HttpStatus.OK).body(service.countMeetingByMonth());
    }
    @GetMapping("/counAssis/{idUser}")
    public ResponseEntity<?> countAssist(@PathVariable("idUser") Long idUser){
        return ResponseEntity.status(HttpStatus.OK).body(service.countMeetingByMonthAssitance(idUser));
    }


}

package com.unsa.meeting_api.dto;

import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class MeetingCalendarDTO {
    private String title;
    private String start;
    private String end;
    private String backgroundColor;
}

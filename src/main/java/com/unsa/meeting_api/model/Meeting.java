package com.unsa.meeting_api.model;

import com.unsa.meeting_api.utils.State;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
import org.springframework.data.annotation.Id;
import org.springframework.data.mongodb.core.mapping.Document;

import java.util.Date;

@Data
@NoArgsConstructor
@AllArgsConstructor
@Document(collection = "meeting")
public class Meeting {
    @Id
    private String id;
    private Integer userId;
    private String title;
    private String description;
    private Invited [] invited;
    private Date date;
    private String time;
    private String qr;
}

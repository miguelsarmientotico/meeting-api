package com.unsa.meeting_api.model;

import com.unsa.meeting_api.utils.State;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
import org.springframework.data.annotation.Id;
import org.springframework.data.mongodb.core.mapping.Document;

import java.util.Date;
import java.util.List;

@Data
@NoArgsConstructor
@AllArgsConstructor
@Document(collection = "user")
public class User {
    @Id
    private String id;
    private String name;
    private String paternalLastName;
    private String maternalLastName;
    private String email;
    //private Date date;
    private String user_id;
}

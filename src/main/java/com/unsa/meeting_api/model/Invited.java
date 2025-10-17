package com.unsa.meeting_api.model;

import com.unsa.meeting_api.utils.State;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
import org.springframework.data.annotation.Id;
import org.springframework.data.mongodb.core.mapping.Document;

@Data
@NoArgsConstructor
@AllArgsConstructor
@Document(collection = "invited")
public class Invited {
    @Id
    private String id;
    private Integer userId;
    private State state;
    private String name;
    private String paternalLastName;
    private String maternalLastName;
    private String email;
}

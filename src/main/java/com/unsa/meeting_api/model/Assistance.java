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
@Document(collection = "assistance")
public class Assistance {
    @Id
    private String id;
    private Long userId;
    private String meeting_id;
}

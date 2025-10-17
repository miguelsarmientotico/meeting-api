package com.unsa.meeting_api.dto;

import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class UserRequestDTO {
    private String name;
    private String email;
    private String apellidoPaterno;
    private String apellidoMaterno;
}

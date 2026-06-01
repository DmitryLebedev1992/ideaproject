package com.dldev.http.dto;

import lombok.Builder;
import lombok.Value;
import com.dldev.http.entity.Role;
import com.dldev.http.entity.Gender;

import java.time.LocalDate;

@Value
@Builder
public class UserDto {
    
    Integer id;
    String name;
    LocalDate birthday;
    String email;
    Role role;
    Gender gender;
}

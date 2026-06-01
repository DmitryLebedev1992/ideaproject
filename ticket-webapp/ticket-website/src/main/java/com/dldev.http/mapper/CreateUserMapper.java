package com.dldev.http.mapper;

import com.dldev.http.dto.CreateUserDto;
import com.dldev.http.entity.Gender;
import com.dldev.http.entity.Role;
import com.dldev.http.entity.User;
import com.dldev.http.util.LocalDateFormatter;

public class CreateUserMapper implements Mapper<CreateUserDto, User> {
    
    private static final CreateUserMapper INSTANCE = new CreateUserMapper();
    
    public static CreateUserMapper getInstance(){
        return INSTANCE;
    }
    
    @Override
    public User mapFrom(CreateUserDto object) {
        return User.builder()
                .name(object.getName())
                .birthday(LocalDateFormatter.format(object.getBirthday()))
                .email(object.getEmail())
                .password(object.getPassword())
                .gender(Gender.valueOf(object.getGender()))
                .role(Role.valueOf(object.getRole()))
                .build();
    }
}

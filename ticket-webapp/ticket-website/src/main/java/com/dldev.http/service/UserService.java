package com.dldev.http.service;

import com.dldev.http.dao.UserDao;
import com.dldev.http.dto.CreateUserDto;
import com.dldev.http.dto.UserDto;
import com.dldev.http.entity.User;
import com.dldev.http.exception.ValidationException;
import com.dldev.http.mapper.CreateUserMapper;
import com.dldev.http.mapper.UserMapper;
import com.dldev.http.validator.CreateUserValidator;
import com.dldev.http.validator.ValidationResult;

import java.util.Optional;

public class UserService {
    private static final UserService INSTANCE = new UserService();
    private final CreateUserValidator createUserValidator = CreateUserValidator.getInstance();
    private final UserDao userDao = UserDao.getInstance();
    private final CreateUserMapper createUserMapper = CreateUserMapper.getInstance();
    private final UserMapper userMapper = UserMapper.getInstance();
    
    public static UserService getInstance(){
        return INSTANCE;
    }
    
    public Optional<UserDto> login(String email, String password){
        return userDao.findByEmailAndPassword(email, password)
                .map(userMapper :: mapFrom);
    }
    
    
    public Integer create(CreateUserDto userDto){
        ValidationResult validationResult = createUserValidator.isValid(userDto);
        
        if (!validationResult.isValid()){
            throw new ValidationException(validationResult.getErrors());
        }{
            User userEntity = createUserMapper.mapFrom(userDto);
            userDao.save(userEntity);
            return userEntity.getId();
        }
        
    }
    
}

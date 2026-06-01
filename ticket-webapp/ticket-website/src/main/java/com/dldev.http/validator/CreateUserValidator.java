package com.dldev.http.validator;

import com.dldev.http.dto.CreateUserDto;
import com.dldev.http.entity.Gender;
import com.dldev.http.util.LocalDateFormatter;

public class CreateUserValidator implements Validator<CreateUserDto> {
    
    private static final CreateUserValidator INSTANCE = new CreateUserValidator();
    
    public static CreateUserValidator getInstance(){
        return INSTANCE;
    }
    
    @Override
    public ValidationResult isValid(CreateUserDto object) {
        ValidationResult validationResult = new ValidationResult();
        
        if (!LocalDateFormatter.isValid(object.getBirthday())){
            validationResult.add(Error.of("invalid.birthday", "Birthday is invalid"));
        }
        
        if (object.getGender() == null || Gender.valueOf(object.getGender()) == null){
            validationResult.add(Error.of("invalid.gender", "Gender in invalid"));
        }
        return validationResult;
    }
}

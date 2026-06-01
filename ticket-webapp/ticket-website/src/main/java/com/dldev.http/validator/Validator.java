package com.dldev.http.validator;

public interface Validator<T> {
    ValidationResult isValid(T object);
}

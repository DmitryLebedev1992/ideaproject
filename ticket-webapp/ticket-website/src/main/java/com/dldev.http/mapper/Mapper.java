package com.dldev.http.mapper;

public interface Mapper<F, T> {
    T mapFrom(F object);
}

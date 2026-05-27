package com.ptit.practiceexercise.exception;

import com.ptit.practiceexercise.model.Book;
import lombok.Getter;

@Getter
public class BadRequestException extends RuntimeException {
    private Object expectedFormat;

    public BadRequestException(String message) {
        super(message);
    }

    public BadRequestException(String message, Object expectedFormat) {
        super(message);
        this.expectedFormat = expectedFormat;
    }
}

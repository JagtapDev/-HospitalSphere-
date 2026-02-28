package com.backend_journey.hospitalsphere.GlobalException;

public class BusinessRuleException extends RuntimeException {
    public BusinessRuleException(String message) {
        super(message);
    }
}

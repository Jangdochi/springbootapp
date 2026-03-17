package com.employee.api.service.common;

import com.employee.api.exception.ResourceNotFoundException;
import org.springframework.http.HttpStatus;

import java.util.function.Supplier;

public class CommonService {
    public static Supplier<ResourceNotFoundException> getResourceNotFoundExceptionSupplier(String msg, Object value) {
        return () -> new ResourceNotFoundException(msg + value, HttpStatus.NOT_FOUND);
    }
}

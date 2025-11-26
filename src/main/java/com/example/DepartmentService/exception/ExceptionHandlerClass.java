package com.example.DepartmentService.exception;

import com.example.DepartmentService.service.DeptResponse;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;

@RestControllerAdvice

public class ExceptionHandlerClass {

    @ExceptionHandler(IllegalArgumentException.class)
    public DeptResponse HandleNullEventIdException(IllegalArgumentException badRequest) {

        DeptResponse DeptResponse = new DeptResponse();
        DeptResponse.setMessage("Event Id is missing in the request header");
        DeptResponse.setStatus("FAILURE");
        DeptResponse.setStatusCode(400);

        return DeptResponse;

    }
}

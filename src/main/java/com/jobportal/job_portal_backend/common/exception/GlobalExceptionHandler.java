package com.jobportal.job_portal_backend.common.exception;


import com.jobportal.job_portal_backend.common.response.ErrorResponse;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;

import java.time.LocalDateTime;

@RestControllerAdvice
public class GlobalExceptionHandler {


    @ExceptionHandler(ResourceNotFoundException.class)
    @ResponseStatus(HttpStatus.NOT_FOUND)
    public ErrorResponse handleNotFound(
            ResourceNotFoundException ex){

        return new ErrorResponse(
                LocalDateTime.now(),
                ex.getMessage(),
                "API"
        );
    }

}
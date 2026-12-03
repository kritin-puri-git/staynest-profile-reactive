package com.example.staynest.profile.reactive.errorhandling.exceptions.base;

import com.example.staynest.profile.reactive.errorhandling.ErrorCode;
import org.springframework.http.HttpStatus;

import java.util.Map;

public abstract class BaseRuntimeException extends RuntimeException{
    public BaseRuntimeException(String message){
        super(message);
    }

    public abstract ErrorCode getErrorCode();
    public abstract String getClientMessage();
    public abstract HttpStatus getHttpStatus();
    public Map<String, String>  getErrorDetails(){
        return null;
    }

}

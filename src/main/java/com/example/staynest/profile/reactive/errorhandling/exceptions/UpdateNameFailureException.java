package com.example.staynest.profile.reactive.errorhandling.exceptions;

import com.example.staynest.profile.reactive.errorhandling.ErrorCode;
import com.example.staynest.profile.reactive.errorhandling.exceptions.base.BaseIllegalStateException;
import org.springframework.http.HttpStatus;

public class UpdateNameFailureException extends BaseIllegalStateException {

    public UpdateNameFailureException(String reason, Exception exception){
        super(reason, exception);
    }
    public UpdateNameFailureException(String reason){
        super(reason);
    }

    @Override
    public ErrorCode getErrorCode(){
        return ErrorCode.UNEXPECTED_ERROR;
    }

    @Override
    public String getClientMessage(){
        return "Something went Wrong. Try updating again";
    }

    @Override
    public HttpStatus getHttpStatus(){
        return HttpStatus.INTERNAL_SERVER_ERROR;
    }

}

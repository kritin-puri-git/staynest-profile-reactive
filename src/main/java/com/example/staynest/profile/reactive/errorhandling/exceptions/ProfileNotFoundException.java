package com.example.staynest.profile.reactive.errorhandling.exceptions;

import com.example.staynest.profile.reactive.errorhandling.ErrorCode;
import com.example.staynest.profile.reactive.errorhandling.exceptions.base.BaseIllegalStateException;
import org.springframework.http.HttpStatus;

public class ProfileNotFoundException extends BaseIllegalStateException {

    public ProfileNotFoundException(String reason, Exception exception){
        super(reason, exception);
    }
    public ProfileNotFoundException(String reason){
        super(reason);
    }

    @Override
    public ErrorCode getErrorCode(){
        return ErrorCode.PROFILE_NOT_FOUND;
    }

    @Override
    public String getClientMessage(){
        return "Profile Not Found";
    }

    @Override
    public HttpStatus getHttpStatus(){
        return HttpStatus.NOT_FOUND;
    }

}

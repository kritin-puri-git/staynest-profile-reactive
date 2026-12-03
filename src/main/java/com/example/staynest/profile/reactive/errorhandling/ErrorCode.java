package com.example.staynest.profile.reactive.errorhandling;

import java.util.HashSet;
import java.util.Set;

public enum ErrorCode {

    VALIDATION_FAILED("VAL-001"),
    VALIDATION_FIELD_FAILED("VAL-002"),

    PROFILE_NOT_FOUND("PRF-001"),

    TOO_MANY_ATTEMPTS("ERR-001"),

    UNEXPECTED_ERROR("UNEX-001"),

    ;

    private final String id;

    private ErrorCode(String id) {
        this.id = id;
    }

    public String getId() {
        return id;
    }


    static{
        Set<String> errorId = new HashSet<>();
        for(ErrorCode errorCode : ErrorCode.values()) {
            if(!errorId.add(errorCode.getId())){
                throw new IllegalStateException("Duplicate error code " + errorCode);
            }
        }
    }

}
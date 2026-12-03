package com.example.staynest.profile.reactive.api.dto.request;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;

public class VerifyUserRequestDto {

    @NotBlank
    @Size(max = 100)
    private String userId;

    @NotBlank
    @Size(max = 100)
    private String password;

    public void setUserId(String userId){
        this.userId = (userId == null) ? null : userId.trim();
    }

    public void setPassword(String password){
        this.password = password;
    }

    public String getUserId(){
        return this.userId;
    }

    public String getPassword(){
        return this.password;
    }
}

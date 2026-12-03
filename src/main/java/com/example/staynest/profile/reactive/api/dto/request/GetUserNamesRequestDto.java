package com.example.staynest.profile.reactive.api.dto.request;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotEmpty;
import jakarta.validation.constraints.Size;

import java.util.List;

public class GetUserNamesRequestDto {

    @NotEmpty(message = "User Ids Cannot be empty")
    @Size(max = 50, message = "Maximum 50 user IDs allowed")
    private List<
            @NotBlank(message = "User ID cannot be null or blank")
                    String
            > userIds;

    public void setUserIds(List<String> userIds){
        this.userIds = userIds;
    }

    public List<String> getUserIds(){
        return this.userIds;
    }

}

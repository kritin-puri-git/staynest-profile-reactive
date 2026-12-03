package com.example.staynest.profile.reactive.api;

import com.example.staynest.profile.reactive.api.dto.request.VerifyUserRequestDto;
import com.example.staynest.profile.reactive.api.dto.response.VerifyUserResponseDto;
import com.example.staynest.profile.reactive.command.verify_user.Status;
import com.example.staynest.profile.reactive.command.verify_user.VerifyUserCommand;
import com.example.staynest.profile.reactive.command.verify_user.VerifyUserCommandHandler;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import reactor.core.publisher.Mono;

import java.nio.charset.StandardCharsets;
import java.security.MessageDigest;

@RestController
@RequestMapping("/v1/profile/verify")
public class VerifyUserController {

    @Value("${staynest.internal.password}")
    private String internalPassword;

    private final VerifyUserCommandHandler verifyUserCommand;

    public VerifyUserController(
            VerifyUserCommandHandler verifyUserCommand
    ){
        this.verifyUserCommand = verifyUserCommand;
    }

    @PostMapping("/internals/userId")
    public Mono<ResponseEntity<VerifyUserResponseDto>> verify(@Valid @RequestBody VerifyUserRequestDto dto) {

        if(!MessageDigest.isEqual(
                internalPassword.getBytes(StandardCharsets.UTF_8),
                dto.getPassword().getBytes(StandardCharsets.UTF_8)
        )){
            return Mono.just(
                    ResponseEntity.status(HttpStatus.UNAUTHORIZED).body(
                            new VerifyUserResponseDto(
                                    false,
                                    "Invalid Credentials"
                            )
                    )
            );
        }

        return this.verifyUserCommand.verify(
                new VerifyUserCommand(
                        dto.getUserId()
                )
        )
                .map(status ->{
                    if(status == Status.EXISTS)
                        return ResponseEntity.status(HttpStatus.OK).body(
                                new VerifyUserResponseDto(
                                        true,
                                        status.name()
                                )
                        );

                    return ResponseEntity.status(HttpStatus.NOT_FOUND).body(
                            new VerifyUserResponseDto(
                                    false,
                                    status.name()
                            )
                    );

                });
    }
}

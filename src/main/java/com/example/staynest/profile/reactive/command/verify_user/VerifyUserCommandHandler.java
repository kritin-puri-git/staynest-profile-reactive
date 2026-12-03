package com.example.staynest.profile.reactive.command.verify_user;

import reactor.core.publisher.Mono;

public interface VerifyUserCommandHandler {

    Mono<Status> verify(VerifyUserCommand command);
}

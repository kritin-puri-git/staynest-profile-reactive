package com.example.staynest.profile.reactive.command.verify_user;

import reactor.core.publisher.Mono;

public interface VerifyUserCommandRepository {
    Mono<Void> saveUserRedis(VerifyUserCommand command, Status status);
}

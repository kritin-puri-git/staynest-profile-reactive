package com.example.staynest.profile.reactive.command.verify_user;

import org.springframework.beans.factory.annotation.Qualifier;
import org.springframework.data.redis.core.ReactiveRedisTemplate;
import org.springframework.stereotype.Repository;
import reactor.core.publisher.Mono;

import java.time.Duration;

@Repository
public class VerifyUserCommandRepositoryImpl
        implements VerifyUserCommandRepository {

    private static final String USER_STATUS_KEY = "profile:verify:user:";

    private final ReactiveRedisTemplate<String, Object> redisTemplate;

    public VerifyUserCommandRepositoryImpl(
            @Qualifier("masterReactiveRedisTemplate")
            ReactiveRedisTemplate<String, Object> redisTemplate
    ){
        this.redisTemplate = redisTemplate;
    }
    @Override
    public Mono<Void> saveUserRedis(VerifyUserCommand command, Status status) {
        String redisKey = USER_STATUS_KEY + command.userId();
        return this.redisTemplate.opsForValue().set(redisKey, status.name(), Duration.ofHours(12))
                .flatMap(saved-> Mono.empty());
    }
}

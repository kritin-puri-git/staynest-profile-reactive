package com.example.staynest.profile.reactive.query.get_me;

import reactor.core.publisher.Mono;

public interface GetMeQueryRepository {

    Mono<UserData> get(GetMeQuery query);
}

package com.example.staynest.profile.reactive.query.get_me;

import reactor.core.publisher.Mono;

public interface GetMeQueryHandler {

    Mono<UserData> get(GetMeQuery query);
}

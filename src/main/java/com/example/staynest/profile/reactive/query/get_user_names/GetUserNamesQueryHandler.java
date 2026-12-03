package com.example.staynest.profile.reactive.query.get_user_names;

import reactor.core.publisher.Flux;

import java.util.List;

public interface GetUserNamesQueryHandler {

    Flux<UserNamesData> get(GetUserNamesQuery query);
}

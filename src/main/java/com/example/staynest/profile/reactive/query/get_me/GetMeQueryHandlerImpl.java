package com.example.staynest.profile.reactive.query.get_me;

import org.springframework.stereotype.Service;
import reactor.core.publisher.Mono;

@Service
public class GetMeQueryHandlerImpl implements GetMeQueryHandler {

    private final GetMeQueryRepository repository;

    public GetMeQueryHandlerImpl(
            GetMeQueryRepository repository
    ){
        this.repository = repository;
    }

    @Override
    public Mono<UserData> get(GetMeQuery query) {

        return this.repository.get(query);
    }
}

package com.example.staynest.profile.reactive.query.get_user_names;

import org.springframework.stereotype.Service;
import reactor.core.publisher.Flux;

@Service
public class GetUserNamesQueryHandlerImpl implements GetUserNamesQueryHandler {

    private final GetUserNamesQueryRepository repository;

    public GetUserNamesQueryHandlerImpl(
            GetUserNamesQueryRepository repository
    ){
        this.repository = repository;
    }

    @Override
    public Flux<UserNamesData> get(GetUserNamesQuery query) {

        return this.repository.get(query);
    }
}

package com.example.staynest.profile.reactive.query.get_user_names;

import co.elastic.clients.elasticsearch._types.FieldValue;
import com.example.staynest.profile.reactive.infrastructure.persistence.elasticsearch.document.ProfilesDocument;
import org.springframework.data.elasticsearch.client.elc.NativeQuery;
import org.springframework.data.elasticsearch.core.ReactiveElasticsearchOperations;
import org.springframework.stereotype.Repository;
import reactor.core.publisher.Flux;

@Repository
public class GetUserNamesQueryRepositoryImpl implements GetUserNamesQueryRepository {

    private final ReactiveElasticsearchOperations operations;

    public GetUserNamesQueryRepositoryImpl(
            ReactiveElasticsearchOperations operations
    ){
        this.operations = operations;
    }

    @Override
    public Flux<UserNamesData> get(GetUserNamesQuery query) {

        NativeQuery quer = NativeQuery.builder()
                .withQuery(q -> q
                        .terms(t -> t
                                .field("publicId")
                                .terms(v -> v
                                        .value(
                                                query.publicIds().stream()
                                                        .map(FieldValue::of)
                                                        .toList()
                                        )
                                )
                        )
                )
                .build();

        return operations.search(quer, ProfilesDocument.class)
                .map(hit -> {
                    ProfilesDocument document = hit.getContent();
                    return new UserNamesData(
                            document.getPublicId(),
                            document.getUsername(),
                            document.getName()

                    );
                });

//        return this.repository.findByPublicIdIn(query.publicIds()) SLOWER
//
//                .map(document->{
//
//                    return new UserData(
//                            document.getPublicId(),
//                            document.getUsername(),
//                            document.getName()
//                    );
//
//                }
//
//                );
    }
}
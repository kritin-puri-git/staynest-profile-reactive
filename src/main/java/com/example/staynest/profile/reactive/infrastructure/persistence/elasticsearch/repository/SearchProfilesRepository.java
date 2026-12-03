package com.example.staynest.profile.reactive.infrastructure.persistence.elasticsearch.repository;

import com.example.staynest.profile.reactive.infrastructure.persistence.elasticsearch.document.ProfilesDocument;
import org.springframework.data.elasticsearch.repository.ReactiveElasticsearchRepository;
import reactor.core.publisher.Flux;

import java.util.List;

public interface SearchProfilesRepository
        extends ReactiveElasticsearchRepository<ProfilesDocument, Long> {


    Flux<ProfilesDocument> findByPublicIdIn(List<String> userIds);
}

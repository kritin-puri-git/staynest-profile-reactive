package com.example.staynest.profile.reactive.query.get_me;

import com.example.staynest.profile.reactive.infrastructure.persistence.elasticsearch.document.ProfilesDocument;
import io.github.kritin_puri_git.crypto.facade.CryptoFacade;
import org.springframework.data.elasticsearch.client.elc.NativeQuery;
import org.springframework.data.elasticsearch.core.ReactiveElasticsearchOperations;
import org.springframework.stereotype.Repository;
import reactor.core.publisher.Mono;

@Repository
public class GetMeQueryRepositoryImpl implements GetMeQueryRepository {

    private final ReactiveElasticsearchOperations operations;
    private final CryptoFacade cryptoFacade;

    public GetMeQueryRepositoryImpl(
            ReactiveElasticsearchOperations operations,
            CryptoFacade cryptoFacade
    ){
        this.operations = operations;
        this.cryptoFacade = cryptoFacade;
    }

    @Override
    public Mono<UserData> get(GetMeQuery query) {

        NativeQuery nativeQuery = NativeQuery.builder()
                .withQuery(q -> q
                        .term(t -> t
                                .field("publicId")
                                .value(query.publicId())
                        )
                )
                .build();

        return operations.search(nativeQuery, ProfilesDocument.class)
                .map(hit -> {
                    ProfilesDocument document = hit.getContent();

                    byte[] encryptedProfilePictureUrl = document.getProfilePictureUrl();
                    Short encryptionVersion = document.getEncryptionVersion();
                    Short encryptionKeyId = document.getEncryptionKeyId();

                    String profilePictureUrl = null;

                    if(encryptedProfilePictureUrl != null){
                        profilePictureUrl = this.cryptoFacade.decrypt(
                                encryptedProfilePictureUrl,
                                encryptionKeyId,
                                encryptionVersion
                        );
                    }


                    return new UserData(
                            document.getPublicId(),
                            document.getUsername(),
                            document.getName(),
                            profilePictureUrl
                    );
                })
                .next();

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
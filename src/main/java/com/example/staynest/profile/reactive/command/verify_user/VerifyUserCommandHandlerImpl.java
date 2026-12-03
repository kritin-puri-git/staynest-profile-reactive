package com.example.staynest.profile.reactive.command.verify_user;

import com.example.staynest.profile.reactive.infrastructure.persistence.mysql.repository.UsersProfileR2dbcRepository;
import com.example.staynest.profile.reactive.validation.Validation;
import io.github.kritin_puri_git.crypto.facade.CryptoFacade;
import org.springframework.stereotype.Service;
import reactor.core.publisher.Mono;

import java.util.List;

@Service
public class VerifyUserCommandHandlerImpl
        implements VerifyUserCommandHandler {

    private final String CLASS_NAME = this.getClass().getSimpleName();

    private final UsersProfileR2dbcRepository userProfileRepository;

    private final CryptoFacade cryptoFacade;

    private final VerifyUserCommandRepository verifyUserRepository;

    public VerifyUserCommandHandlerImpl(
            UsersProfileR2dbcRepository userProfileRepository,
            CryptoFacade cryptoFacade,
            VerifyUserCommandRepository verifyUserRepository
    ){
        this.userProfileRepository = userProfileRepository;
        this.cryptoFacade = cryptoFacade;
        this.verifyUserRepository = verifyUserRepository;
    }

    @Override
    public Mono<Status> verify(VerifyUserCommand command) {

        List<byte[]> publicIdHashList = this.cryptoFacade.getHashCandidates(command.userId());

        return this.userProfileRepository.findEncryptionDataByPublicIdHashIn(publicIdHashList)
                .filter(projection->{
                    byte[] publicId = projection.getPublicId();
                    byte[] publicIdHash = projection.getPublicIdHash();
                    Short encryptionVersion = projection.getEncryptionVersion();
                    Short encryptionKeyId = projection.getEncryptionKeyId();
                    Long version = projection.getVersion();

                    try {

                        Validation.validate(publicId, "publicId", CLASS_NAME);
                        Validation.validate(publicIdHash, "publicIdHash", CLASS_NAME);
                        Validation.validate(encryptionVersion, "encryptionVersion", CLASS_NAME);
                        Validation.validate(encryptionKeyId, "encryptionKeyId", CLASS_NAME);
                        Validation.validate(version, "version", CLASS_NAME);
                    } catch (IllegalArgumentException e) {
                        return false;
                    }

                    return true;
                })
                .filter(projection -> {

                    String plainPublicId = this.cryptoFacade.decrypt(
                            projection.getPublicId(),
                            projection.getEncryptionKeyId(),
                            projection.getEncryptionVersion()
                    );

                    return command.userId().equals(plainPublicId);
                })
                .next()
                .flatMap(projection ->
                        this.verifyUserRepository.saveUserRedis(command, Status.EXISTS)
                                .thenReturn(Status.EXISTS)
                )
                .switchIfEmpty(
                        this.verifyUserRepository.saveUserRedis(command, Status.NOT_FOUND)
                                .thenReturn(Status.NOT_FOUND)
                )
                ;
    }
}

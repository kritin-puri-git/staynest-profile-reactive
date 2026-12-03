package com.example.staynest.profile.reactive.errorhandling;

import com.example.staynest.profile.reactive.api.dto.response.ErrorResponseDTO;
import com.example.staynest.profile.reactive.api.dto.response.wrapper.ApiResponseDTO;
import com.example.staynest.profile.reactive.errorhandling.exceptions.InvalidAuthFieldsException;
import com.example.staynest.profile.reactive.errorhandling.exceptions.base.BaseIllegalStateException;
import com.example.staynest.profile.reactive.errorhandling.exceptions.base.BaseRuntimeException;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.MethodArgumentNotValidException;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;
import org.springframework.web.bind.support.WebExchangeBindException;

import java.util.HashMap;
import java.util.Map;

@RestControllerAdvice
public class GlobalExceptionHandler {

    @ExceptionHandler(WebExchangeBindException.class)
    public ResponseEntity<ApiResponseDTO<ErrorResponseDTO>> handleMethodArgumentNotValidException(
            WebExchangeBindException e
    ) {
        Map<String, String> errors = new HashMap<>();

        e.getBindingResult().getFieldErrors().forEach(error -> {
            errors.put(error.getField(), error.getDefaultMessage());
        });

        return handleBaseRuntimeException(new InvalidAuthFieldsException(errors));
    }

    @ExceptionHandler(BaseRuntimeException.class)
    public ResponseEntity<ApiResponseDTO<ErrorResponseDTO>> handleBaseRuntimeException(
            BaseRuntimeException ex
    ){

        System.out.println("BASE_RUN:" + ex);

        return ResponseEntity.status(ex.getHttpStatus()).body(
                ApiResponseDTO.error(
                        "Profile Error",
                        ErrorResponseDTO.of(ex.getErrorCode(),
                                ex.getClientMessage(), ex.getErrorDetails())
                )
        );
    }

    @ExceptionHandler(BaseIllegalStateException.class)
    public ResponseEntity<ApiResponseDTO<ErrorResponseDTO>> handleBaseIllegalStateException(
            BaseIllegalStateException ex
    ){

        System.out.println("BASE:" + ex);
        return ResponseEntity.status(ex.getHttpStatus()).body(
                ApiResponseDTO.error(
                        "Profile Error",
                        ErrorResponseDTO.of(ex.getErrorCode(),
                                ex.getClientMessage(), null)
                )
        );
    }

    @ExceptionHandler(Exception.class)
    public ResponseEntity<ApiResponseDTO<ErrorResponseDTO>> handleGlobalException(Exception ex){

        System.out.println("EXC: " + ex);
        ex.printStackTrace();
        return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).body(
                ApiResponseDTO.error(
                        "Unexpected Profile Error",
                        ErrorResponseDTO.of(ErrorCode.UNEXPECTED_ERROR,
                                "Something went wrong", null)
                )
        );
    }
}
package com.userManagement.dto.common;

import com.fasterxml.jackson.annotation.JsonInclude;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.Instant;

@Data
@AllArgsConstructor
@NoArgsConstructor
@Builder
@JsonInclude(JsonInclude.Include.NON_NULL)
public class ResponseDTO<T> {

    private T data;
    private String message;
    private Instant timestamp;

    public ResponseDTO(T data, String message) {
        this.data = data;
        this.message = message;
        this.timestamp = Instant.now();
    }
}

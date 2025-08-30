package com.Lele.to_do_list.exception.dto;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.ZonedDateTime;
import java.util.List;

@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
@JsonIgnoreProperties(ignoreUnknown = true)
public class ExceptionDetails {
    private ZonedDateTime timestamp;
    private String message;
    private String path;
    private List<FieldErrorDetails> fieldErrorDetails;
}

package com.scotiabank.bcs.currencycatalog.dto;

import com.fasterxml.jackson.annotation.JsonInclude;
import com.fasterxml.jackson.annotation.JsonProperty;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.OffsetDateTime;
import java.util.List;
import java.util.UUID;

/**
 * Envoltorio de respuesta para errores.
 * Mapea empty_data_response + notification del contrato OpenAPI.
 */
@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
@JsonInclude(JsonInclude.Include.NON_NULL)
public class ErrorResponse {

    @JsonProperty("data")
    private String data;

    @JsonProperty("notifications")
    private List<Notification> notifications;

    @Data
    @Builder
    @NoArgsConstructor
    @AllArgsConstructor
    @JsonInclude(JsonInclude.Include.NON_NULL)
    public static class Notification {

        @JsonProperty("category")
        private String category;

        @JsonProperty("code")
        private String code;

        @JsonProperty("message")
        private String message;

        @JsonProperty("description")
        private String description;

        @JsonProperty("action")
        private String action;

        @JsonProperty("uuid")
        private String uuid;

        @JsonProperty("timestamp")
        private String timestamp;

        @JsonProperty("severity")
        private String severity;

        public static Notification of(String code, String message, String severity) {
            return Notification.builder()
                    .code(code)
                    .message(message)
                    .severity(severity)
                    .uuid(UUID.randomUUID().toString())
                    .timestamp(OffsetDateTime.now().toString())
                    .build();
        }
    }
}

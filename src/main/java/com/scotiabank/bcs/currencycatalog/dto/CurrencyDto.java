package com.scotiabank.bcs.currencycatalog.dto;

import com.fasterxml.jackson.annotation.JsonProperty;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

/**
 * DTO de moneda que se expone en la respuesta REST.
 * Campos mapeados al snake_case del contrato OpenAPI.
 */
@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class CurrencyDto {

    @JsonProperty("currency_code")
    private String currencyCode;

    @JsonProperty("country_code")
    private String countryCode;

    @JsonProperty("country_name")
    private String countryName;

    @JsonProperty("currency_name")
    private String currencyName;
}

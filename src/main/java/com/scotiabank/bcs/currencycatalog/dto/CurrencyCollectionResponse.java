package com.scotiabank.bcs.currencycatalog.dto;

import com.fasterxml.jackson.annotation.JsonInclude;
import com.fasterxml.jackson.annotation.JsonProperty;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.util.List;

/**
 * Envoltorio de respuesta para colección de monedas.
 * Mapea currency_collection_response del contrato OpenAPI.
 */
@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
@JsonInclude(JsonInclude.Include.NON_NULL)
public class CurrencyCollectionResponse {

    @JsonProperty("data")
    private List<CurrencyDto> data;

    @JsonProperty("pagination")
    private PaginationDto pagination;
}

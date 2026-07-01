package com.scotiabank.bcs.currencycatalog.dto;

import com.fasterxml.jackson.annotation.JsonProperty;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

/**
 * Metadatos de paginación incluidos en la respuesta de colección.
 */
@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class PaginationDto {

    @JsonProperty("page")
    private int page;

    @JsonProperty("page_size")
    private int pageSize;

    @JsonProperty("total_records")
    private long totalRecords;
}

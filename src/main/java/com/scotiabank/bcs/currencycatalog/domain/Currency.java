package com.scotiabank.bcs.currencycatalog.domain;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;
import org.springframework.data.annotation.Id;
import org.springframework.data.mongodb.core.index.Indexed;
import org.springframework.data.mongodb.core.mapping.Document;
import org.springframework.data.mongodb.core.mapping.Field;

/**
 * Documento MongoDB que representa una moneda según ISO 4217 / país ISO 3166-1 alpha-2.
 */
@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
@Document(collection = "currencies")
public class Currency {

    @Id
    private String id;

    /** Código de moneda ISO 4217, ej. "USD" */
    @Indexed(unique = false)
    @Field("currency_code")
    private String currencyCode;

    /** Código de país ISO 3166-1 alpha-2, ej. "US" */
    @Indexed
    @Field("country_code")
    private String countryCode;

    /** Nombre del país, ej. "United States" */
    @Field("country_name")
    private String countryName;

    /** Nombre de la moneda, ej. "US Dollar" */
    @Field("currency_name")
    private String currencyName;
}

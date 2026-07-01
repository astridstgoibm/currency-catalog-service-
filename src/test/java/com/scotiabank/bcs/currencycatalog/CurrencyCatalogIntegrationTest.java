package com.scotiabank.bcs.currencycatalog;

import com.scotiabank.bcs.currencycatalog.domain.Currency;
import com.scotiabank.bcs.currencycatalog.dto.CurrencyCollectionResponse;
import com.scotiabank.bcs.currencycatalog.repository.CurrencyRepository;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.boot.test.web.client.TestRestTemplate;
import org.springframework.boot.test.web.server.LocalServerPort;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;

import static org.assertj.core.api.Assertions.assertThat;

/**
 * Test de integración completo (MongoDB embebido via Flapdoodle).
 */
@SpringBootTest(webEnvironment = SpringBootTest.WebEnvironment.RANDOM_PORT)
class CurrencyCatalogIntegrationTest {

    @LocalServerPort
    private int port;

    @Autowired
    private TestRestTemplate rest;

    @Autowired
    private CurrencyRepository repository;

    @BeforeEach
    void setUp() {
        repository.deleteAll();
        repository.save(Currency.builder()
                .currencyCode("MXN").countryCode("MX")
                .countryName("Mexico").currencyName("Mexican Peso").build());
        repository.save(Currency.builder()
                .currencyCode("USD").countryCode("US")
                .countryName("United States").currencyName("US Dollar").build());
    }

    private String baseUrl() {
        return "http://localhost:" + port + "/api/v1/reference-data/currency-catalog/currencies";
    }

    @Test
    @DisplayName("GET /currencies → 200 con todos los registros")
    void getCurrencies_returnsAll() {
        ResponseEntity<CurrencyCollectionResponse> resp =
                rest.getForEntity(baseUrl(), CurrencyCollectionResponse.class);

        assertThat(resp.getStatusCode()).isEqualTo(HttpStatus.OK);
        assertThat(resp.getBody()).isNotNull();
        assertThat(resp.getBody().getData()).hasSize(2);
    }

    @Test
    @DisplayName("GET /currencies?country_code=MX → filtra por país")
    void getCurrencies_filtersByCountry() {
        ResponseEntity<CurrencyCollectionResponse> resp =
                rest.getForEntity(baseUrl() + "?country_code=MX", CurrencyCollectionResponse.class);

        assertThat(resp.getStatusCode()).isEqualTo(HttpStatus.OK);
        assertThat(resp.getBody().getData()).hasSize(1);
        assertThat(resp.getBody().getData().get(0).getCurrencyCode()).isEqualTo("MXN");
    }

    @Test
    @DisplayName("GET /currencies?country_code=xx → 400 por formato inválido")
    void getCurrencies_invalidCountryCode_returns400() {
        ResponseEntity<String> resp =
                rest.getForEntity(baseUrl() + "?country_code=xx", String.class);

        assertThat(resp.getStatusCode()).isEqualTo(HttpStatus.BAD_REQUEST);
    }

    @Test
    @DisplayName("GET /currencies?page=1&page_size=1 → paginación funcional")
    void getCurrencies_pagination() {
        ResponseEntity<CurrencyCollectionResponse> resp =
                rest.getForEntity(baseUrl() + "?page=1&page_size=1", CurrencyCollectionResponse.class);

        assertThat(resp.getStatusCode()).isEqualTo(HttpStatus.OK);
        assertThat(resp.getBody().getData()).hasSize(1);
        assertThat(resp.getBody().getPagination().getTotalRecords()).isEqualTo(2);
    }
}

package com.scotiabank.bcs.currencycatalog.controller;

import com.scotiabank.bcs.currencycatalog.dto.CurrencyCollectionResponse;
import com.scotiabank.bcs.currencycatalog.service.CurrencyService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.Parameter;
import io.swagger.v3.oas.annotations.media.Content;
import io.swagger.v3.oas.annotations.media.Schema;
import io.swagger.v3.oas.annotations.responses.ApiResponse;
import io.swagger.v3.oas.annotations.responses.ApiResponses;
import io.swagger.v3.oas.annotations.security.SecurityRequirement;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.validation.constraints.Pattern;
import jakarta.validation.constraints.Positive;
import lombok.RequiredArgsConstructor;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

/**
 * Controlador REST – Catálogo de monedas.
 * <p>
 * Ruta base: /api/v1/reference-data/currency-catalog (context-path + mapping)
 */
@Validated
@RestController
@RequestMapping("/currency-catalog")
@RequiredArgsConstructor
@Tag(name = "currency-catalog", description = "Catálogo de monedas ISO 4217")
@SecurityRequirement(name = "bearer_auth")
public class CurrencyCatalogController {

    private final CurrencyService currencyService;

    /**
     * GET /currencies
     * Retorna el catálogo completo o filtrado por país.
     */
    @GetMapping(value = "/currencies", produces = MediaType.APPLICATION_JSON_VALUE)
    @Operation(
            operationId = "get_currencies",
            summary     = "Obtener catálogo de monedas",
            description = "Retorna el catálogo de monedas. Permite filtrar por país usando el parámetro country_code."
    )
    @ApiResponses({
            @ApiResponse(responseCode = "200", description = "Catálogo obtenido exitosamente",
                    content = @Content(schema = @Schema(implementation = CurrencyCollectionResponse.class))),
            @ApiResponse(responseCode = "400", description = "Bad Request",         content = @Content),
            @ApiResponse(responseCode = "401", description = "Unauthorized",        content = @Content),
            @ApiResponse(responseCode = "403", description = "Forbidden",           content = @Content),
            @ApiResponse(responseCode = "404", description = "Resource Not Found",  content = @Content),
            @ApiResponse(responseCode = "500", description = "Internal Server Error", content = @Content)
    })
    public ResponseEntity<CurrencyCollectionResponse> getCurrencies(

            @Parameter(description = "Código de país ISO 3166-1 alpha-2 (2 letras mayúsculas)")
            @RequestParam(name = "country_code", required = false)
            @Pattern(regexp = "^[A-Z]{2}$", message = "country_code debe ser 2 letras mayúsculas (ej. MX)")
            String countryCode,

            @Parameter(description = "Número de página (base 1)")
            @RequestParam(name = "page", required = false)
            @Positive(message = "page debe ser un entero positivo")
            Integer page,

            @Parameter(description = "Tamaño de página")
            @RequestParam(name = "page_size", required = false)
            @Positive(message = "page_size debe ser un entero positivo")
            Integer pageSize
    ) {
        CurrencyCollectionResponse response = currencyService.getCurrencies(countryCode, page, pageSize);
        return ResponseEntity.ok(response);
    }
}

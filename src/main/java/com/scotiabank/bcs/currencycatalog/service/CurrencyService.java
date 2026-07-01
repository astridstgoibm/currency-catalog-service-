package com.scotiabank.bcs.currencycatalog.service;

import com.scotiabank.bcs.currencycatalog.domain.Currency;
import com.scotiabank.bcs.currencycatalog.dto.CurrencyCollectionResponse;
import com.scotiabank.bcs.currencycatalog.dto.CurrencyDto;
import com.scotiabank.bcs.currencycatalog.dto.PaginationDto;
import com.scotiabank.bcs.currencycatalog.repository.CurrencyRepository;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;

import java.util.List;

/**
 * Lógica de negocio para el catálogo de monedas.
 */
@Slf4j
@Service
@RequiredArgsConstructor
public class CurrencyService {

    private static final int DEFAULT_PAGE      = 0;
    private static final int DEFAULT_PAGE_SIZE = 20;
    private static final int MAX_PAGE_SIZE     = 1000;

    private final CurrencyRepository repository;

    /**
     * Obtiene el catálogo completo o filtrado por país.
     *
     * @param countryCode código ISO 3166-1 alpha-2 (opcional)
     * @param page        número de página base-1 (el contrato usa base-1, internamente Spring usa base-0)
     * @param pageSize    tamaño de página
     * @return respuesta paginada con la lista de monedas
     */
    public CurrencyCollectionResponse getCurrencies(String countryCode, Integer page, Integer pageSize) {
        int resolvedPage     = (page != null && page > 0) ? page - 1 : DEFAULT_PAGE;
        int resolvedPageSize = (pageSize != null && pageSize > 0)
                ? Math.min(pageSize, MAX_PAGE_SIZE)
                : DEFAULT_PAGE_SIZE;

        Pageable pageable = PageRequest.of(resolvedPage, resolvedPageSize);

        Page<Currency> result;
        if (countryCode != null && !countryCode.isBlank()) {
            log.debug("Filtrando por country_code={}", countryCode);
            result = repository.findByCountryCode(countryCode.toUpperCase(), pageable);
        } else {
            log.debug("Consultando catálogo completo, page={} size={}", resolvedPage, resolvedPageSize);
            result = repository.findAll(pageable);
        }

        List<CurrencyDto> data = result.getContent().stream()
                .map(this::toDto)
                .toList();

        PaginationDto pagination = PaginationDto.builder()
                .page(resolvedPage + 1)      // devolver base-1 al cliente
                .pageSize(resolvedPageSize)
                .totalRecords(result.getTotalElements())
                .build();

        return CurrencyCollectionResponse.builder()
                .data(data)
                .pagination(pagination)
                .build();
    }

    // ------------------------------------------------------------------ mapeo

    private CurrencyDto toDto(Currency c) {
        return CurrencyDto.builder()
                .currencyCode(c.getCurrencyCode())
                .countryCode(c.getCountryCode())
                .countryName(c.getCountryName())
                .currencyName(c.getCurrencyName())
                .build();
    }
}

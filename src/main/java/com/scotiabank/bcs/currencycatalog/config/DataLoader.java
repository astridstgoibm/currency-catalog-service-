package com.scotiabank.bcs.currencycatalog.config;

import com.scotiabank.bcs.currencycatalog.domain.Currency;
import com.scotiabank.bcs.currencycatalog.repository.CurrencyRepository;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.boot.CommandLineRunner;
import org.springframework.stereotype.Component;

import java.util.List;

/**
 * Carga datos de semilla al iniciar si la colección está vacía.
 * Incluye un subconjunto representativo de ISO 4217 / ISO 3166-1 alpha-2.
 * En producción, reemplazar con una carga desde archivo o migración Mongock.
 */
@Slf4j
@Component
@RequiredArgsConstructor
public class DataLoader implements CommandLineRunner {

    private final CurrencyRepository repository;

    @Override
    public void run(String... args) {
        if (repository.findFirstBy().isPresent()) {
            log.info("Colección 'currencies' ya contiene datos – omitiendo carga inicial.");
            return;
        }

        log.info("Insertando datos semilla en la colección 'currencies'...");
        repository.saveAll(seedData());
        log.info("Datos semilla insertados: {} registros.", repository.count());
    }

    private List<Currency> seedData() {
        return List.of(
                currency("USD", "US", "United States",       "US Dollar"),
                currency("USD", "EC", "Ecuador",             "US Dollar"),
                currency("EUR", "DE", "Germany",             "Euro"),
                currency("EUR", "FR", "France",              "Euro"),
                currency("EUR", "ES", "Spain",               "Euro"),
                currency("EUR", "IT", "Italy",               "Euro"),
                currency("MXN", "MX", "Mexico",              "Mexican Peso"),
                currency("COP", "CO", "Colombia",            "Colombian Peso"),
                currency("CLP", "CL", "Chile",               "Chilean Peso"),
                currency("PEN", "PE", "Peru",                "Peruvian Sol"),
                currency("ARS", "AR", "Argentina",           "Argentine Peso"),
                currency("BRL", "BR", "Brazil",              "Brazilian Real"),
                currency("GBP", "GB", "United Kingdom",      "Pound Sterling"),
                currency("JPY", "JP", "Japan",               "Japanese Yen"),
                currency("CNY", "CN", "China",               "Chinese Yuan"),
                currency("CAD", "CA", "Canada",              "Canadian Dollar"),
                currency("AUD", "AU", "Australia",           "Australian Dollar"),
                currency("CHF", "CH", "Switzerland",         "Swiss Franc"),
                currency("INR", "IN", "India",               "Indian Rupee"),
                currency("SGD", "SG", "Singapore",           "Singapore Dollar"),
                currency("HKD", "HK", "Hong Kong",           "Hong Kong Dollar"),
                currency("SEK", "SE", "Sweden",              "Swedish Krona"),
                currency("NOK", "NO", "Norway",              "Norwegian Krone"),
                currency("DKK", "DK", "Denmark",             "Danish Krone"),
                currency("NZD", "NZ", "New Zealand",         "New Zealand Dollar"),
                currency("ZAR", "ZA", "South Africa",        "South African Rand"),
                currency("GTQ", "GT", "Guatemala",           "Guatemalan Quetzal"),
                currency("HNL", "HN", "Honduras",            "Honduran Lempira"),
                currency("NIO", "NI", "Nicaragua",           "Nicaraguan Córdoba"),
                currency("CRC", "CR", "Costa Rica",          "Costa Rican Colón"),
                currency("PAB", "PA", "Panama",              "Panamanian Balboa"),
                currency("DOP", "DO", "Dominican Republic",  "Dominican Peso"),
                currency("BOB", "BO", "Bolivia",             "Boliviano"),
                currency("PYG", "PY", "Paraguay",            "Paraguayan Guaraní"),
                currency("UYU", "UY", "Uruguay",             "Uruguayan Peso"),
                currency("VES", "VE", "Venezuela",           "Venezuelan Bolívar Soberano")
        );
    }

    private Currency currency(String code, String country, String countryName, String currencyName) {
        return Currency.builder()
                .currencyCode(code)
                .countryCode(country)
                .countryName(countryName)
                .currencyName(currencyName)
                .build();
    }
}

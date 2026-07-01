package com.scotiabank.bcs.currencycatalog.repository;

import com.scotiabank.bcs.currencycatalog.domain.Currency;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.mongodb.repository.MongoRepository;
import org.springframework.stereotype.Repository;

import java.util.Optional;

/**
 * Repositorio MongoDB para la colección "currencies".
 * Spring Data genera la implementación en tiempo de arranque.
 */
@Repository
public interface CurrencyRepository extends MongoRepository<Currency, String> {

    /**
     * Filtra por código de país (ISO 3166-1 alpha-2) con paginación.
     *
     * @param countryCode código de 2 letras mayúsculas, ej. "MX"
     * @param pageable    parámetros de página y tamaño
     * @return página de monedas para ese país
     */
    Page<Currency> findByCountryCode(String countryCode, Pageable pageable);

    /**
     * Comprueba si ya existe al menos un documento en la colección.
     * Útil en el DataLoader para evitar re-insertar datos semilla.
     */
    Optional<Currency> findFirstBy();
}

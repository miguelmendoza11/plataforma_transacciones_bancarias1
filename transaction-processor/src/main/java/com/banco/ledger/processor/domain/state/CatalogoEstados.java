package com.banco.ledger.processor.domain.state;

import com.banco.ledger.contracts.EstadoTransaccion;

import java.util.Collections;
import java.util.EnumMap;
import java.util.Map;
import java.util.Optional;

/** Busca el estado por su nombre (para leerlo de la base de datos). */
final class CatalogoEstados {

    private static final Map<EstadoTransaccion, EstadoTransaccionState> POR_NOMBRE = crearCatalogo();

    private CatalogoEstados() {
        throw new AssertionError("No instanciable");
    }

    private static Map<EstadoTransaccion, EstadoTransaccionState> crearCatalogo() {
        Map<EstadoTransaccion, EstadoTransaccionState> catalogo = new EnumMap<>(EstadoTransaccion.class);
        catalogo.put(EstadoTransaccion.RECIBIDA, new Recibida());
        catalogo.put(EstadoTransaccion.PROCESANDO, new Procesando());
        catalogo.put(EstadoTransaccion.COMPLETED, new Completada());
        catalogo.put(EstadoTransaccion.REJECTED, new Rechazada());
        catalogo.put(EstadoTransaccion.SOSPECHOSA, new Sospechosa());
        return Collections.unmodifiableMap(catalogo);
    }

    static EstadoTransaccionState buscar(EstadoTransaccion nombre) {
        return Optional.ofNullable(POR_NOMBRE.get(nombre))
                .orElseThrow(() -> new IllegalArgumentException("Estado sin implementacion: " + nombre));
    }
}

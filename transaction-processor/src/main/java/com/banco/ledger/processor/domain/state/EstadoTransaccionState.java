package com.banco.ledger.processor.domain.state;

import com.banco.ledger.contracts.EstadoTransaccion;

/** Patron State: cada estado sobrescribe solo las transiciones que puede hacer. */
public sealed interface EstadoTransaccionState
        permits Recibida, Procesando, Completada, Rechazada, Sospechosa {

    /** Estado con el que nace toda transaccion. */
    static EstadoTransaccionState inicial() {
        return new Recibida();
    }

    /** Devuelve el estado a partir de su nombre. */
    static EstadoTransaccionState desde(EstadoTransaccion nombre) {
        if (nombre == null) {
            throw new IllegalArgumentException("El nombre del estado no puede ser nulo");
        }
        return CatalogoEstados.buscar(nombre);
    }

    default EstadoTransaccionState iniciarProcesamiento() {
        throw new TransicionInvalidaException("iniciar el procesamiento de", nombre());
    }

    default EstadoTransaccionState completar() {
        throw new TransicionInvalidaException("completar", nombre());
    }

    default EstadoTransaccionState rechazar() {
        throw new TransicionInvalidaException("rechazar", nombre());
    }

    default EstadoTransaccionState marcarComoSospechosa() {
        throw new TransicionInvalidaException("marcar como sospechosa", nombre());
    }

    /** Nombre del estado tal como viaja en los eventos de Kafka. */
    EstadoTransaccion nombre();
}

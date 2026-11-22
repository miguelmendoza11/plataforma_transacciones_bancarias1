package com.banco.ledger.processor.domain.state;

import com.banco.ledger.contracts.EstadoTransaccion;

import java.util.Objects;

/** Se lanza cuando el estado actual no permite la transicion. */
public class TransicionInvalidaException extends IllegalStateException {

    private final String accion;
    private final EstadoTransaccion estadoActual;

    public TransicionInvalidaException(String accion, EstadoTransaccion estadoActual) {
        super("No se puede " + Objects.requireNonNull(accion, "accion no puede ser nula")
                + " una transaccion en estado "
                + Objects.requireNonNull(estadoActual, "estadoActual no puede ser nulo"));
        this.accion = accion;
        this.estadoActual = estadoActual;
    }

    public String accion() {
        return accion;
    }

    public EstadoTransaccion estadoActual() {
        return estadoActual;
    }
}

package com.banco.ledger.processor.domain.validation;

import com.banco.ledger.contracts.Validaciones;

/** Resultado de una regla: aprobada, o rechazada con su motivo. */
public record ResultadoValidacion(boolean esAprobada, String motivo) {

    public ResultadoValidacion {
        if (!esAprobada) {
            motivo = Validaciones.noVacio(motivo, "motivo");
        }
    }

    public static ResultadoValidacion aprobada() {
        return new ResultadoValidacion(true, null);
    }

    public static ResultadoValidacion rechazada(String motivo) {
        return new ResultadoValidacion(false, motivo);
    }
}

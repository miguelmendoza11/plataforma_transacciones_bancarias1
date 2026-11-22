package com.banco.ledger.processor.domain.validation;

import com.banco.ledger.contracts.MontoDinero;
import com.banco.ledger.processor.domain.model.CuentaBancaria;
import com.banco.ledger.processor.domain.model.Transaccion;

import java.util.Objects;

/** Regla: el monto no puede pasar del maximo (100000 por defecto). */
public record MontoMaximoPorTransaccionRule(MontoDinero maximo) implements ReglaValidacion {

    static final String MOTIVO = "AMOUNT_LIMIT_EXCEEDED";

    public MontoMaximoPorTransaccionRule {
        Objects.requireNonNull(maximo, "El monto maximo no puede ser nulo");
    }

    @Override
    public ResultadoValidacion evaluar(Transaccion tx, CuentaBancaria origen) {
        Objects.requireNonNull(tx, "La transaccion no puede ser nula");
        return tx.monto().esMayorQue(maximo)
                ? ResultadoValidacion.rechazada(MOTIVO)
                : ResultadoValidacion.aprobada();
    }
}

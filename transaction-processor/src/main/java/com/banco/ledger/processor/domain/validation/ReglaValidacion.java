package com.banco.ledger.processor.domain.validation;

import com.banco.ledger.processor.domain.model.CuentaBancaria;
import com.banco.ledger.processor.domain.model.Transaccion;

/** Patron Strategy: regla de validacion de una transferencia. */
public interface ReglaValidacion {

    ResultadoValidacion evaluar(Transaccion tx, CuentaBancaria origen);
}

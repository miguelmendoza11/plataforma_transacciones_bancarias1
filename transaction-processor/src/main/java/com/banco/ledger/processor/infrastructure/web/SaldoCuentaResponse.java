package com.banco.ledger.processor.infrastructure.web;

import com.banco.ledger.processor.domain.model.CuentaBancaria;
import com.fasterxml.jackson.annotation.JsonProperty;

import java.math.BigDecimal;

/** DTO de salida del GET /cuentas: { "usuario": "A", "saldo": 1000000.00 }. */
public record SaldoCuentaResponse(
        @JsonProperty("usuario") String usuario,
        @JsonProperty("saldo") BigDecimal saldo) {

    public static SaldoCuentaResponse desde(CuentaBancaria cuenta) {
        return new SaldoCuentaResponse(cuenta.usuario(), cuenta.saldo().valor());
    }
}

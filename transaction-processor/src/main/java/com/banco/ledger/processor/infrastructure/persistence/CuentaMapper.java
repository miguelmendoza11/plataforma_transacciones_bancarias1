package com.banco.ledger.processor.infrastructure.persistence;

import com.banco.ledger.processor.domain.model.CuentaBancaria;
import com.banco.ledger.processor.domain.model.Saldo;

/** Convierte CuentaBancaria <-> CuentaJpaEntity. */
final class CuentaMapper {

    private CuentaMapper() {
        throw new AssertionError("No instanciable");
    }

    static CuentaBancaria toDomain(CuentaJpaEntity entidad) {
        return CuentaBancaria.reconstituir(entidad.usuario(), Saldo.de(entidad.saldo()));
    }

    static CuentaJpaEntity toEntity(CuentaBancaria cuenta) {
        return new CuentaJpaEntity(cuenta.usuario(), cuenta.saldo().valor());
    }

    static void actualizar(CuentaJpaEntity entidad, CuentaBancaria cuenta) {
        entidad.actualizarSaldo(cuenta.saldo().valor());
    }
}

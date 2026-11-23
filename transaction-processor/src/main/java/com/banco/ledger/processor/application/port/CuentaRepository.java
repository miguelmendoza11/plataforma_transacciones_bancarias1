package com.banco.ledger.processor.application.port;

import com.banco.ledger.processor.domain.model.CuentaBancaria;

import java.util.List;
import java.util.Optional;

/** Puerto para buscar y guardar cuentas. */
public interface CuentaRepository {

    Optional<CuentaBancaria> buscarPorUsuario(String usuario);

    List<CuentaBancaria> listarTodas();

    void guardar(CuentaBancaria cuenta);
}

package com.banco.ledger.processor.application;

import com.banco.ledger.processor.application.port.CuentaRepository;
import com.banco.ledger.processor.domain.model.CuentaBancaria;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.Objects;

/** Caso de uso de solo lectura: el saldo actual de cada cuenta. */
@Service
public class ConsultarSaldosService {

    private final CuentaRepository cuentaRepository;

    public ConsultarSaldosService(CuentaRepository cuentaRepository) {
        this.cuentaRepository = Objects.requireNonNull(cuentaRepository);
    }

    @Transactional(readOnly = true)
    public List<CuentaBancaria> listar() {
        return cuentaRepository.listarTodas();
    }
}

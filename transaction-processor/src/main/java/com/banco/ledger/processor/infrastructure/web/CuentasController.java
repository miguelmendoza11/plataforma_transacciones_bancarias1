package com.banco.ledger.processor.infrastructure.web;

import com.banco.ledger.processor.application.ConsultarSaldosService;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;
import java.util.Objects;

/** GET /cuentas: saldos para el dashboard. Solo lectura, el dinero se mueve por RabbitMQ. */
@RestController
@CrossOrigin(origins = "http://localhost:8081")
public class CuentasController {

    private final ConsultarSaldosService service;

    public CuentasController(ConsultarSaldosService service) {
        this.service = Objects.requireNonNull(service);
    }

    @GetMapping("/cuentas")
    public List<SaldoCuentaResponse> listar() {
        return service.listar().stream()
                .map(SaldoCuentaResponse::desde)
                .toList();
    }
}

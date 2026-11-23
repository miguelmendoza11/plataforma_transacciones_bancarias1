package com.banco.ledger.processor.infrastructure.web;

import com.banco.ledger.processor.application.ConsultarSaldosService;
import com.banco.ledger.processor.domain.model.CuentaBancaria;
import com.banco.ledger.processor.domain.model.Saldo;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import java.math.BigDecimal;
import java.util.List;

import static org.assertj.core.api.Assertions.assertThat;
import static org.mockito.Mockito.when;

@ExtendWith(MockitoExtension.class)
class CuentasControllerTest {

    @Mock
    private ConsultarSaldosService service;

    @InjectMocks
    private CuentasController controller;

    @Test
    void convierteCadaCuentaEnUsuarioYSaldo() {
        // Arrange
        when(service.listar()).thenReturn(List.of(
                CuentaBancaria.abrir("A", Saldo.de("980000.00")),
                CuentaBancaria.abrir("B", Saldo.de("1020000.00"))));

        // Act
        List<SaldoCuentaResponse> respuesta = controller.listar();

        // Assert
        assertThat(respuesta).containsExactly(
                new SaldoCuentaResponse("A", new BigDecimal("980000.00")),
                new SaldoCuentaResponse("B", new BigDecimal("1020000.00")));
    }
}

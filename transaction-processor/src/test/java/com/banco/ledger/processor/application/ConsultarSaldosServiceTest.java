package com.banco.ledger.processor.application;

import com.banco.ledger.processor.application.port.CuentaRepository;
import com.banco.ledger.processor.domain.model.CuentaBancaria;
import com.banco.ledger.processor.domain.model.Saldo;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import java.util.List;

import static org.assertj.core.api.Assertions.assertThat;
import static org.mockito.Mockito.when;

@ExtendWith(MockitoExtension.class)
class ConsultarSaldosServiceTest {

    @Mock
    private CuentaRepository cuentaRepository;

    @InjectMocks
    private ConsultarSaldosService service;

    @Test
    void devuelveLasCuentasDelRepositorio() {
        // Arrange
        List<CuentaBancaria> cuentas = List.of(
                CuentaBancaria.abrir("A", Saldo.de("1000000.00")),
                CuentaBancaria.abrir("B", Saldo.de("500.00")));
        when(cuentaRepository.listarTodas()).thenReturn(cuentas);

        // Act
        List<CuentaBancaria> resultado = service.listar();

        // Assert
        assertThat(resultado).isEqualTo(cuentas);
    }
}

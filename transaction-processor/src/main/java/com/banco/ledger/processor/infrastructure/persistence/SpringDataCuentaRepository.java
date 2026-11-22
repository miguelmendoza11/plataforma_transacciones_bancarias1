package com.banco.ledger.processor.infrastructure.persistence;

import org.springframework.data.jpa.repository.JpaRepository;

/** Repositorio Spring Data de la tabla "cuentas". */
public interface SpringDataCuentaRepository extends JpaRepository<CuentaJpaEntity, String> {
}

package com.banco.ledger.processor.infrastructure.persistence;

import com.banco.ledger.processor.application.port.CuentaRepository;
import com.banco.ledger.processor.domain.model.CuentaBancaria;
import org.springframework.data.domain.Sort;
import org.springframework.stereotype.Component;

import java.util.List;
import java.util.Objects;
import java.util.Optional;

/** Adaptador JPA del puerto CuentaRepository. */
@Component
public class JpaCuentaRepositoryAdapter implements CuentaRepository {

    private final SpringDataCuentaRepository repository;

    public JpaCuentaRepositoryAdapter(SpringDataCuentaRepository repository) {
        this.repository = Objects.requireNonNull(repository);
    }

    @Override
    public Optional<CuentaBancaria> buscarPorUsuario(String usuario) {
        return repository.findById(usuario).map(CuentaMapper::toDomain);
    }

    @Override
    public List<CuentaBancaria> listarTodas() {
        return repository.findAll(Sort.by("usuario")).stream()
                .map(CuentaMapper::toDomain)
                .toList();
    }

    @Override
    public void guardar(CuentaBancaria cuenta) {
        // se modifica la entidad cargada para que @Version funcione
        CuentaJpaEntity entidad = repository.findById(cuenta.usuario())
                .map(existente -> {
                    CuentaMapper.actualizar(existente, cuenta);
                    return existente;
                })
                .orElseGet(() -> CuentaMapper.toEntity(cuenta));
        repository.save(entidad);
    }
}

package br.com.fiapbank.model;


/**
 * Classe abstrata para garantir que toda entidade tenha um ID (UUID).
 */

import java.time.LocalDate;
import java.util.Objects;
import java.util.UUID;

public abstract class BaseEntity {
    private final UUID id;
    private final LocalDate dataCriacao;

    public BaseEntity() {
        this.id = UUID.randomUUID();
        this.dataCriacao = LocalDate.now();
    }

    public UUID getId() { return id; }
    public LocalDate getDataCriacao() { return dataCriacao; }

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (o == null || getClass() != o.getClass()) return false;
        BaseEntity that = (BaseEntity) o;
        return Objects.equals(id, that.id);
    }

    @Override
    public int hashCode() {
        return Objects.hash(id);
    }
}
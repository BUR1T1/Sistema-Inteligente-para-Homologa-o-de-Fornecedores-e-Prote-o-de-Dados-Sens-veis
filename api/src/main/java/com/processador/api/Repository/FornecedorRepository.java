package com.processador.api.Repository;

import jakarta.persistence.Id;
import org.apache.poi.ss.formula.functions.T;
import org.springframework.data.jpa.repository.JpaRepository;

public interface FornecedorRepository extends JpaRepository<T, Id> {
}

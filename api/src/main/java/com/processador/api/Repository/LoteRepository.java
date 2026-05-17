package com.processador.api.Repository;

import jakarta.persistence.Id;
import org.apache.poi.ss.formula.functions.T;
import org.springframework.data.jpa.repository.JpaRepository;

public interface LoteRepository extends JpaRepository<T, Id> {
}

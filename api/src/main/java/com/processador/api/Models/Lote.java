package com.processador.api.Models;

import com.processador.api.Util.StatusAuditoria;
import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import org.springframework.data.annotation.Id;

import java.time.LocalDate;

@Entity
public class Lote {

    @Id
    @GeneratedValue(strategy = GenerationType.AUTO)
    private Id id;

    private StatusAuditoria statusAuditoria;

    @Column(nullable = false , name = "DT_ENV")
    private LocalDate data_de_envio;

    public Id getId() {
        return id;
    }

    public void setId(Id id) {
        this.id = id;
    }

    public StatusAuditoria getStatusAuditoria() {
        return statusAuditoria;
    }

    public void setStatusAuditoria(StatusAuditoria statusAuditoria) {
        this.statusAuditoria = statusAuditoria;
    }

    public LocalDate getData_de_envio() {
        return data_de_envio;
    }

    public void setData_de_envio(LocalDate data_de_envio) {
        this.data_de_envio = data_de_envio;
    }
}

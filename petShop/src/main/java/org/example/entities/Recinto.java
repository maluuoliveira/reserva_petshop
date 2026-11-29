package org.example.entities;

import org.example.enuns.StatusRecinto;
import org.example.enuns.TipoRecinto;

import java.util.UUID;

public class Recinto {
    private String id = UUID.randomUUID().toString();

    public String getId() { return id; }

    public void setId(String id) {
        if (id == null || id.isBlank()) throw new IllegalArgumentException("ID é obrigatório");
        this.id = id;
    }

    private TipoRecinto tipo;
    private StatusRecinto status;

    public Recinto(TipoRecinto tipo) {
        setTipo(tipo);
        this.status = StatusRecinto.DISPONIVEL;
    }

    public Recinto(TipoRecinto tipo, StatusRecinto status) {
        setTipo(tipo); setStatus(status);
    }

    public StatusRecinto getStatus() {
        return status;
    }

    public TipoRecinto getTipo() {
        return tipo;
    }

    public void setTipo(TipoRecinto tipo) {
        if (tipo == null) throw new IllegalArgumentException("Tipo de recinto é obrigatório"); this.tipo = tipo;
    }
    public void setStatus(StatusRecinto status) { if (status == null) throw new IllegalArgumentException("Status do recinto é obrigatório"); this.status = status; }
}

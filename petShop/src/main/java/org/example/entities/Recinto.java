package org.example.entities;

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
    private String status;

    public Recinto(TipoRecinto tipo, String status) {
        setTipo(tipo); setStatus(status);
    }

    public String getStatus() {
        return status;
    }

    public TipoRecinto getTipo() {
        return tipo;
    }

    public void setTipo(TipoRecinto tipo) {
        if (tipo == null) throw new IllegalArgumentException("Tipo de recinto é obrigatório"); this.tipo = tipo;
    }
    public void setStatus(String status) { if (status == null || status.isBlank()) throw new IllegalArgumentException("Status do recinto é obrigatório"); this.status = status.trim(); }
}

package org.example.entities;

import org.example.enuns.TipoRecinto;
import jakarta.persistence.*;

@Entity
@Table(name = "recintos")
public class Recinto {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "id")
    private Long id;

    @Enumerated(EnumType.STRING)
    private TipoRecinto tipo;
    private String status;

    public Recinto(TipoRecinto tipo, String status) {
        this.tipo = tipo;
        this.status = status;
    }

    public Recinto() {}

    public Long getId() { return id; }

    public void setId(Long id) { this.id = id; }

    public String getStatus() {
        return status;
    }

    public TipoRecinto getTipo() {
        return tipo;
    }

    public void setTipo(TipoRecinto tipo) {
        this.tipo = tipo;
    }
}

package org.example.entities;

import org.example.enuns.Especie;
import org.example.enuns.PortePetEnum;
import org.example.enuns.TemperamentoPetEnum;
import jakarta.persistence.*;

@Entity
@Table(name = "pets")
public class  Pet {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "id")
    private Long id;
    private String nome;
    private Integer idade;

    @Enumerated(EnumType.STRING)
    private TemperamentoPetEnum temperamento;

    @Enumerated(EnumType.STRING)
    private PortePetEnum porte;

    @Enumerated(EnumType.STRING)
    private Especie especie;

    @Column(name = "descricao_especie")
    private String descricaoEspecie;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "tutor_id")
    private Tutor tutor;

    public Pet(String nome, Integer idade, TemperamentoPetEnum temperamento, PortePetEnum porte, Especie especie, String descricaoEspecie, Tutor tutor) {
        this.nome = nome;
        this.idade = idade;
        this.temperamento = temperamento;
        this.porte = porte;
        this.especie = especie;
        validaEspecie(especie, descricaoEspecie);
        this.descricaoEspecie = descricaoEspecie;
        this.tutor = tutor;
    }

    public Pet (){}

    public Long getId() { return id; }

    public void setId(Long id) { this.id = id; }

    public String getNome() {
        return nome;
    }

    public Integer getIdade() {
        return idade;
    }

    public TemperamentoPetEnum getTemperamento() {
        return temperamento;
    }

    public PortePetEnum getPorte() {
        return porte;
    }

    public Especie getEspecie() {return especie;}

    public String getDescricaoEspecie() { return descricaoEspecie;}

    public Tutor getTutor() { return tutor;}

    public void setIdade(Integer idade) {
        this.idade = idade;
    }

    public void setNome(String nome) {
        this.nome = nome;
    }

    public void setTemperamento(TemperamentoPetEnum temperamento) {
        this.temperamento = temperamento;
    }

    public void setPorte(PortePetEnum porte) {
        this.porte = porte;
    }

    public void setEspecie( Especie especie) {this.especie = especie;}

    public void setDescricaoEspecie( String descricaoEspecie) {this.descricaoEspecie = descricaoEspecie;}

    public void setTutor(Tutor tutor) {this.tutor = tutor;}

    private void validaEspecie(Especie especie, String descricaoEspecie ){
        if(especie.equals(Especie.OUTRO)){
            if(descricaoEspecie == null || descricaoEspecie.isBlank()) {
                throw new IllegalArgumentException("É necessário adicionar a descrição da especie");
            }
        }
    }
}

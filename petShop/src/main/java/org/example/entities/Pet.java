package org.example.entities;

import org.example.enuns.Especie;
import org.example.enuns.PortePetEnum;
import org.example.enuns.TemperamentoPetEnum;

import java.util.UUID;

public class  Pet {
    private String id = UUID.randomUUID().toString();
    public String getId() { return id; }
    public void setId(String id) { if (id == null || id.isBlank()) throw new IllegalArgumentException("ID é obrigatório"); this.id = id; }

    private String nome;
    private Integer idade;
    private TemperamentoPetEnum temperamento;
    private PortePetEnum porte;
    private Especie especie;
    private String descricaoEspecie;
    private Tutor tutor;

    public Pet(String nome, Integer idade, TemperamentoPetEnum temperamento, PortePetEnum porte, Especie especie, String descricaoEspecie, Tutor tutor) {
        setNome(nome); setIdade(idade); setTemperamento(temperamento); setPorte(porte);
        validaEspecie(especie, descricaoEspecie);
        this.especie = especie;
        this.descricaoEspecie = descricaoEspecie;
        setTutor(tutor);
    }

    public Pet (){}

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
        if (idade == null || idade < 0) throw new IllegalArgumentException("Idade do pet deve ser zero ou maior");
        this.idade = idade;
    }

    public void setNome(String nome) {
        this.nome = obrigatorio(nome, "Nome do pet");
    }

    public void setTemperamento(TemperamentoPetEnum temperamento) {
        this.temperamento = obrigatorio(temperamento, "Temperamento");
    }

    public void setPorte(PortePetEnum porte) {
        this.porte = obrigatorio(porte, "Porte");
    }

    public void setEspecie(Especie especie) { this.especie = obrigatorio(especie, "Espécie"); validaEspecie(especie, descricaoEspecie); }

    public void setDescricaoEspecie(String descricaoEspecie) { validaEspecie(especie, descricaoEspecie); this.descricaoEspecie = descricaoEspecie; }

    public void setTutor(Tutor tutor) {this.tutor = obrigatorio(tutor, "Tutor");}

    private void validaEspecie(Especie especie, String descricaoEspecie ){
        if (especie == null) throw new IllegalArgumentException("Espécie é obrigatória");
        if(especie.equals(Especie.OUTRO)){
            if(descricaoEspecie == null || descricaoEspecie.isBlank()) {
                throw new IllegalArgumentException("É necessário adicionar a descrição da especie");
            }
        }
    }
    private static <T> T obrigatorio(T valor, String campo) { if (valor == null) throw new IllegalArgumentException(campo + " é obrigatório"); return valor; }
    private static String obrigatorio(String valor, String campo) { if (valor == null || valor.isBlank()) throw new IllegalArgumentException(campo + " é obrigatório"); return valor.trim(); }
}

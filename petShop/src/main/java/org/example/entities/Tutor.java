package org.example.entities;

import org.example.auxiliares.Cpf;
import org.example.auxiliares.Email;
import org.example.enuns.Especie;

import java.util.List;
import java.util.UUID;

public class Tutor {
    private String id = UUID.randomUUID().toString();

    public String getId() { return id; }

    public void setId(String id) {
        if (id == null || id.isBlank()) throw new IllegalArgumentException("ID é obrigatório");
        this.id = id;
    }

    private String nome;
    private Cpf cpf;
    private Email email;
    private String telefone;
    private List<Pet> pets = List.of();

    public Tutor() {
}

    public Tutor(String nome, Cpf cpf, Email email, String telefone, List<Pet> pets) {
        setNome(nome); setCpf(cpf); setEmail(email); setTelefone(telefone); setPets(pets);
    }

    public String getNome() {
        return nome;
    }

    public void setNome(String nome) {
        if (nome == null || nome.isBlank()) throw new IllegalArgumentException("Nome é obrigatório");
        this.nome = nome.trim();
    }

    public Cpf getCpf() {
        return cpf;
    }

    public void setCpf(Cpf cpf) {
        if (cpf == null) throw new IllegalArgumentException("CPF é obrigatório"); this.cpf = cpf;
    }

    public Email getEmail() {
        return email;
    }

    public void setEmail(String email) {
        this.email = new Email(email);
    }

    public void setEmail(Email email) {
        if (email == null) throw new IllegalArgumentException("E-mail é obrigatório"); this.email = email;
    }

    public String getTelefone() {
        return telefone;
    }

    public void setTelefone(String telefone) {
        if (telefone == null || telefone.isBlank()) throw new IllegalArgumentException("Telefone é obrigatório"); this.telefone = telefone.trim();
    }

    public List<Pet> getPets() {
        return pets;
    }

    public void setPets(List<Pet> pets) {
        if (pets == null) throw new IllegalArgumentException("Lista de pets é obrigatória"); this.pets = pets;
    }

}

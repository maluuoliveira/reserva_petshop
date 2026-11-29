package org.example.auxiliares;

public record Email(String email) {

    public Email {
        if (email == null) {
            System.out.println("Email é obrigatório");
            throw new NullPointerException("Email é obrigatório");
        }
        if (email.isBlank() || !email.matches("^[^\\s@]+@[^\\s@]+\\.[^\\s@]+$")) {
            throw new IllegalArgumentException("Email invalido");
        }
    }
}

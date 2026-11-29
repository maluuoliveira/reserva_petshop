package org.example.auxiliares;

public record Cpf(String valor) {
    public Cpf {
        if (valor == null) throw new IllegalArgumentException("CPF é obrigatório");
        valor = valor.replaceAll("[^0-9]", "").trim();
        if (valor.length() != 11 || valor.chars().distinct().count() == 1 || !digitosValidos(valor))
            throw new IllegalArgumentException("CPF inválido");
    }

    private static boolean digitosValidos(String cpf) {
        int soma = 0;
        for (int i = 0; i < 9; i++) soma += (cpf.charAt(i) - '0') * (10 - i);
        int primeiro = (soma * 10) % 11;
        if (primeiro == 10) primeiro = 0;
        if (primeiro != cpf.charAt(9) - '0') return false;
        soma = 0;
        for (int i = 0; i < 10; i++) soma += (cpf.charAt(i) - '0') * (11 - i);
        int segundo = (soma * 10) % 11;
        if (segundo == 10) segundo = 0;
        return segundo == cpf.charAt(10) - '0';
    }
}

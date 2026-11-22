package org.example.persistence;

import jakarta.persistence.AttributeConverter;
import jakarta.persistence.Converter;
import org.example.auxiliares.Cpf;

@Converter
public class CpfConverter implements AttributeConverter<Cpf, String> {
    @Override
    public String convertToDatabaseColumn(Cpf cpf) {
        return cpf == null ? null : cpf.valor();
    }

    @Override
    public Cpf convertToEntityAttribute(String valor) {
        return valor == null ? null : new Cpf(valor);
    }
}

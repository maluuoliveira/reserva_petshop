package org.example.persistence;

import jakarta.persistence.AttributeConverter;
import jakarta.persistence.Converter;
import org.example.auxiliares.Email;

@Converter
public class EmailConverter implements AttributeConverter<Email, String> {
    @Override
    public String convertToDatabaseColumn(Email email) {
        return email == null ? null : email.email();
    }

    @Override
    public Email convertToEntityAttribute(String valor) {
        return valor == null ? null : new Email(valor);
    }
}

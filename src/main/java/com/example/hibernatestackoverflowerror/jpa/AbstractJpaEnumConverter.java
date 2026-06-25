package com.example.hibernatestackoverflowerror.jpa;

import jakarta.persistence.AttributeConverter;
import jakarta.persistence.Converter;

@Converter
public abstract class AbstractJpaEnumConverter<T extends Enum<T>>
    implements AttributeConverter<T, String> {

  @Override
  public String convertToDatabaseColumn(T t) {
    return null;
  }

  @Override
  public T convertToEntityAttribute(String s) {
    return null;
  }
}

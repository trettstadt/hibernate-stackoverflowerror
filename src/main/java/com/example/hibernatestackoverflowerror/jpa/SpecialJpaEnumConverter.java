package com.example.hibernatestackoverflowerror.jpa;

import jakarta.persistence.Converter;

@Converter
public abstract class SpecialJpaEnumConverter<T extends Enum<T>>
    extends AbstractJpaEnumConverter<T> {

  @Override
  public T convertToEntityAttribute(String s) {
    return null;
  }
}

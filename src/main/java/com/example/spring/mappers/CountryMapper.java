package com.example.spring.mappers;

import com.example.spring.dtos.CountryDTO;
import com.example.spring.entities.Country;
import org.mapstruct.Mapper;

@Mapper(componentModel = "spring")
public interface CountryMapper {
    CountryDTO toDto(Country country);
    Country toEntity(CountryDTO countryDTO);
}

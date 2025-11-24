package com.example.spring.services;

import com.example.spring.dtos.CountryDTO;

import java.util.List;

public interface CountryService {
    List<CountryDTO> getAll();
    CountryDTO getById(Long id);
    CountryDTO createCountry(CountryDTO countryDto);
    CountryDTO updateCountry(Long id, CountryDTO countryDTO);
    boolean deleteCountry(Long id);
}

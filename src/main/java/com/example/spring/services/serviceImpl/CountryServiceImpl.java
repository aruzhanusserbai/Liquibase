package com.example.spring.services.serviceImpl;

import com.example.spring.dtos.CountryDTO;
import com.example.spring.entities.Country;
import com.example.spring.mappers.CountryMapper;
import com.example.spring.repositories.CountryRepository;
import com.example.spring.services.CountryService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;
import java.util.Objects;

@Service
@RequiredArgsConstructor
public class CountryServiceImpl implements CountryService {
    private final CountryRepository countryRepository;
    private final CountryMapper countryMapper;

    public List<CountryDTO> getAll(){
        List<Country> countries = countryRepository.findAll();
        List<CountryDTO> countryDTOList = new ArrayList<>();

        countries.forEach(country -> countryDTOList.add(countryMapper.toDto(country)));

        return countryDTOList;
    }


    public CountryDTO getById(Long id){
        Country country = countryRepository.findById(id).orElseThrow();
        return countryMapper.toDto(country);
    }


    public CountryDTO createCountry(CountryDTO countryDTO){
        Country country = countryMapper.toEntity(countryDTO);

        countryRepository.save(country);
        return countryMapper.toDto(country);
    }


    public CountryDTO updateCountry(Long id, CountryDTO countryDTO){
        Country country = countryRepository.findById(id).orElseThrow();
        Country updatedCountry = countryMapper.toEntity(countryDTO);

        country.setName(updatedCountry.getName());
        country.setCode(updatedCountry.getCode());

        countryRepository.save(country);
        return countryMapper.toDto(country);
    }


    public boolean deleteCountry(Long id){
        countryRepository.deleteById(id);
        Country check = countryRepository.findById(id).orElse(null);

        return Objects.isNull(check);
    }
}

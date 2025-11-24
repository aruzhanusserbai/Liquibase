package com.example.spring.controllers;

import com.example.spring.dtos.CountryDTO;
import com.example.spring.services.serviceImpl.CountryServiceImpl;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.RequestEntity;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Objects;

@RestController
@RequiredArgsConstructor
@RequestMapping("/country")
public class CountryController {
    private final CountryServiceImpl countryService;

    @GetMapping
    public ResponseEntity<?> getAll(){
        List<CountryDTO> countries = countryService.getAll();

        if(countries.isEmpty()){
            return new ResponseEntity<>(HttpStatus.NO_CONTENT);
        }else{
            return ResponseEntity.ok(countries);
        }
    }

    @GetMapping("/{id}")
    public ResponseEntity<?> getById(@PathVariable Long id){
        CountryDTO countryDTO = countryService.getById(id);

        if(Objects.isNull(countryDTO)){
            return new ResponseEntity<>(HttpStatus.NO_CONTENT);
        }else{
            return ResponseEntity.ok(countryDTO);
        }
    }

    @PostMapping("/create")
    public ResponseEntity<?> create(@RequestBody CountryDTO countryDTO){
        CountryDTO country = countryService.createCountry(countryDTO);

        if(Objects.isNull(country)){
            return new ResponseEntity<>(HttpStatus.NO_CONTENT);
        }else{
            return ResponseEntity.ok(country);
        }
    }

    @PutMapping("/{id}/update")
    public ResponseEntity<?> update(@PathVariable Long id, @RequestBody CountryDTO countryDTO){
        CountryDTO country = countryService.updateCountry(id, countryDTO);

        if(Objects.isNull(country)){
            return new ResponseEntity<>(HttpStatus.NO_CONTENT);
        }else{
            return ResponseEntity.ok(country);
        }
    }

    @DeleteMapping("/{id}/delete")
    public ResponseEntity<?> delete(@PathVariable Long id) {
        boolean check = countryService.deleteCountry(id);

        if(check){
            return new ResponseEntity<>(HttpStatus.OK);
        }else {
            return new ResponseEntity<>(HttpStatus.EXPECTATION_FAILED);
        }
    }

}

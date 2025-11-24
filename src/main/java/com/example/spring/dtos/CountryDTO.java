package com.example.spring.dtos;

import lombok.Builder;
import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
@Builder
public class CountryDTO {
    private Long id;
    private String name;
    private String code;
}

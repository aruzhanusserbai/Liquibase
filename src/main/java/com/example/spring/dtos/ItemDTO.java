package com.example.spring.dtos;

import lombok.Builder;
import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
@Builder
public class ItemDTO {
    private Long id;
    private String name;
    private int price;
    private int quantity;
    private Long manufacturer_id;
}

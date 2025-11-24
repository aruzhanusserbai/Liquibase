package com.example.spring.mappers;

import com.example.spring.dtos.CountryDTO;
import com.example.spring.dtos.ItemDTO;
import com.example.spring.entities.Item;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;

@Mapper(componentModel = "spring")
public interface ItemMapper {
    @Mapping(source = "manufacturer.id", target = "manufacturer_id")
    ItemDTO toDto(Item item);

    @Mapping(source = "manufacturer_id", target = "manufacturer.id")
    Item toEntity(ItemDTO itemDTO);
}

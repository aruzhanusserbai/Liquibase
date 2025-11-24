package com.example.spring.services;

import com.example.spring.dtos.ItemDTO;
import com.example.spring.entities.Item;

import java.util.List;

public interface ItemService {
    List<ItemDTO> getAll();
    ItemDTO getById(Long id);
    ItemDTO createItem(ItemDTO itemDTO);
    ItemDTO updateItem(Long id, ItemDTO itemDTO);
    boolean deleteItem(Long id);
}

package com.example.spring.services.serviceImpl;

import com.example.spring.dtos.ItemDTO;
import com.example.spring.entities.Item;
import com.example.spring.mappers.ItemMapper;
import com.example.spring.repositories.ItemRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;
import java.util.Objects;

@Service
@RequiredArgsConstructor
public class ItemServiceImpl {
    private final ItemRepository itemRepository;
    private final ItemMapper itemMapper;

    public List<ItemDTO> getAll(){
        List<Item> items = itemRepository.findAll();
        List<ItemDTO> itemDTOList = new ArrayList<>();

        items.forEach(item -> itemDTOList.add(itemMapper.toDto(item)));

        return itemDTOList;
    }


    public ItemDTO getById(Long id){
        Item item = itemRepository.findById(id).orElseThrow();
        return itemMapper.toDto(item);
    }


    public ItemDTO createItem(ItemDTO itemDTO){
        Item item = itemMapper.toEntity(itemDTO);

        itemRepository.save(item);
        return itemMapper.toDto(item);
    }


    public ItemDTO updateItem(Long id, ItemDTO itemDTO){
        Item item = itemRepository.findById(id).orElseThrow();
        Item updatedItem = itemMapper.toEntity(itemDTO);

        item.setName(updatedItem.getName());
        item.setPrice(updatedItem.getPrice());
        item.setQuantity(updatedItem.getQuantity());
        item.setManufacturer(updatedItem.getManufacturer());

        itemRepository.save(item);
        return itemMapper.toDto(item);
    }


    public boolean deleteItem(Long id){
        itemRepository.deleteById(id);
        Item check = itemRepository.findById(id).orElse(null);

        return Objects.isNull(check);
    }


}

package com.example.spring.controllers;

import com.example.spring.dtos.ItemDTO;
import com.example.spring.services.serviceImpl.ItemServiceImpl;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Objects;

@RestController
@RequiredArgsConstructor
@RequestMapping("/item")
public class ItemController {
    private final ItemServiceImpl itemService;

    @GetMapping
    public ResponseEntity<?> getAll(){
        List<ItemDTO> items = itemService.getAll();

        if(items.isEmpty()){
            return new ResponseEntity<>(HttpStatus.NO_CONTENT);
        }else{
            return ResponseEntity.ok(items);
        }
    }

    @GetMapping("/{id}")
    public ResponseEntity<?> getById(@PathVariable Long id){
        ItemDTO itemDTO = itemService.getById(id);

        if(Objects.isNull(itemDTO)){
            return new ResponseEntity<>(HttpStatus.NO_CONTENT);
        }else{
            return ResponseEntity.ok(itemDTO);
        }
    }

    @PostMapping("/create")
    public ResponseEntity<?> create(@RequestBody ItemDTO itemDTO){
        ItemDTO item = itemService.createItem(itemDTO);

        if(Objects.isNull(item)){
            return new ResponseEntity<>(HttpStatus.NO_CONTENT);
        }else{
            return ResponseEntity.ok(item);
        }
    }

    @PutMapping("/{id}/update")
    public ResponseEntity<?> update(@PathVariable Long id, @RequestBody ItemDTO itemDTO){
        ItemDTO item = itemService.updateItem(id, itemDTO);

        if(Objects.isNull(item)){
            return new ResponseEntity<>(HttpStatus.NO_CONTENT);
        }else{
            return ResponseEntity.ok(item);
        }
    }

    @DeleteMapping("/{id}/delete")
    public ResponseEntity<?> delete(@PathVariable Long id) {
        boolean check = itemService.deleteItem(id);

        if(check){
            return new ResponseEntity<>(HttpStatus.OK);
        }else {
            return new ResponseEntity<>(HttpStatus.EXPECTATION_FAILED);
        }
    }



}

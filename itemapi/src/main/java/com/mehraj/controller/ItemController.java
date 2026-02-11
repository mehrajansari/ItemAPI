package com.mehraj.controller;

import com.mehraj.entities.Item;
import com.mehraj.service.ItemService;
import jakarta.validation.Valid;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.Optional;

@RestController
@RequestMapping("/items")
public class ItemController {


        private  ItemService itemService;

        public ItemController(ItemService itemService) {
            this.itemService = itemService;
        }


        @PostMapping
        public ResponseEntity<Item> addItem(@Valid @RequestBody Item item) {
            return ResponseEntity.ok(itemService.addItem(item));
        }


        @GetMapping("/{id}")
        public ResponseEntity<?> getItem(@PathVariable Long id) {
            Optional<Item> item = itemService.getItemById(id);

            if (item.isPresent()) {
                return ResponseEntity.ok(item.get());
            } else {
                return ResponseEntity.notFound().build();
            }
        }
    }


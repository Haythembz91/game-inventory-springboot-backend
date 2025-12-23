package com.example.gameinventory.controller;
import org.springframework.web.bind.annotation.*;
import java.util.List;
import com.example.gameinventory.model.EquippedItem;
import com.example.gameinventory.repository.EquippedItemRepository;


@RestController
@RequestMapping("/api/equippedItems")
@CrossOrigin(origins = "http://localhost:4200")
public class EquippedItems {

    private final EquippedItemRepository repo;

    public EquippedItems(EquippedItemRepository repo) {
        this.repo = repo;
    }

    @GetMapping
    public List<EquippedItem> getEquippedItems() {
        return repo.findAll();
    }
}

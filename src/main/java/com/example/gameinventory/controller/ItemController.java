package com.example.gameinventory.controller;
import org.springframework.web.bind.annotation.*;
import java.util.List;
import com.example.gameinventory.model.Item;
import com.example.gameinventory.repository.ItemRepository;


@RestController
@RequestMapping("/api/items")
@CrossOrigin(origins = "http://localhost:4200")
public class ItemController {

    private final ItemRepository repo;

    public ItemController(ItemRepository repo) {
        this.repo = repo;
    }

    @GetMapping
    public List<Item> getAllItems() {
        return repo.findAll();
    }
}

package com.example.gameinventory.controller;
import org.springframework.web.bind.annotation.*;
import java.util.List;
import com.example.gameinventory.model.Item;
import com.example.gameinventory.repository.ItemRepository;
import java.util.Map;
import com.example.gameinventory.model.EquippedItem;
import com.example.gameinventory.repository.EquippedItemRepository;

@RestController
@RequestMapping("/api")
@CrossOrigin(origins = "http://localhost:4200")
public class EquipController {

    private final EquippedItemRepository repo;
    public EquipController(EquippedItemRepository repo) { this.repo = repo; }

    @PostMapping("/equip")
    public Map<String, Object> equipItem(@RequestBody EquippedItem item) {
        long itemCount = repo.count();
        if(itemCount < 6) {
            repo.save(item);
            return Map.of("message", "item equipped successfully", "equippedItems", repo.findAll());
        }
        return Map.of("message", "You cannot equip more than 6 items");
    }

    @DeleteMapping("/equip")
    public Map<String, Object> unequipItem(@RequestBody EquippedItem item) {
        String id = item.getId();
        repo.deleteById(id);
        return Map.of("message", "item unequipped successfully", "equippedItems", repo.findAll());
    }

}

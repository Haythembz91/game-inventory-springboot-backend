package com.example.gameinventory.controller;

import org.springframework.web.bind.annotation.*;
import com.example.gameinventory.repository.ItemRepository;
import com.example.gameinventory.model.Item;
import org.springframework.http.ResponseEntity;
import org.springframework.web.multipart.MultipartFile;
import com.cloudinary.utils.ObjectUtils;
import com.cloudinary.Cloudinary;
import org.springframework.beans.factory.annotation.Autowired;


import java.util.HashMap;
import java.util.Map;
import java.util.UUID;
@RestController
@RequestMapping("/api")
@CrossOrigin(origins = "http://localhost:4200")

public class AddItem {

    private final ItemRepository repo;

    @Autowired
    private Cloudinary cloudinary;

    public AddItem(ItemRepository repo) {
        this.repo = repo;
    }
    @PostMapping(value = "/add", consumes = {"multipart/form-data"})
    public ResponseEntity<?> addItem(
            @RequestPart("data") Item data,
            @RequestPart("icon") MultipartFile icon
    ) {
        try{
            String uniqueId = UUID.randomUUID().toString();

            Map uploadResult = cloudinary.uploader().upload(
                    icon.getBytes(),
                    ObjectUtils.asMap(
                            "folder", "game_inventory/items_icons",
                            "public_id", uniqueId
                    )
            );
            data.setIcon(uploadResult.get("secure_url").toString());
            repo.save(data);
            Map<String, String> response = new HashMap<>();
            response.put("message", "Item added successfully");
            return ResponseEntity.ok(response);
        }catch (Exception e) {
            Map<String, String> response = new HashMap<>();
            response.put("message", "Item not added");
            return ResponseEntity.status(400).body(response);
        }
    }
}
package com.example.gameinventory.repository;

import org.springframework.data.mongodb.repository.MongoRepository;
import com.example.gameinventory.model.EquippedItem;

public interface EquippedItemRepository extends MongoRepository<EquippedItem, String> {
}

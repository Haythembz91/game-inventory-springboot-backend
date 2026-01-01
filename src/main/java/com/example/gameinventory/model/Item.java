package com.example.gameinventory.model;

import org.springframework.data.annotation.Id;
import org.springframework.data.mongodb.core.mapping.Document;

@Document(collection = "items")
public class Item {

    @Id
    private String id; // maps to MongoDB _id

    private String name;
    private String description;
    private String type;
    private String rarity;

    private Integer damage;
    private Integer defense;
    private Integer attackSpeed;
    private Integer healAmount;

    private boolean isOwned;
    private boolean isEquipped;

    private String icon;
    private int buyPrice;
    private int sellPrice;

    public Item() {}

    // Getters and Setters
    public String getId() { return id; }
    public void setId(String id) { this.id = id; }


    public String getName() { return name; }
    public void setName(String name) { this.name = name; }

    public String getDescription() { return description; }
    public void setDescription(String description) { this.description = description; }

    public String getType() { return type; }
    public void setType(String type) { this.type = type; }

    public String getRarity() { return rarity; }
    public void setRarity(String rarity) { this.rarity = rarity; }

    public Integer getDamage() { return damage; }
    public void setDamage(Integer damage) { this.damage = damage; }

    public Integer getDefense() { return defense; }
    public void setDefense(Integer defense) { this.defense = defense; }

    public Integer getAttackSpeed() { return attackSpeed; }
    public void setAttackSpeed(Integer attackSpeed) { this.attackSpeed = attackSpeed; }

    public Integer getHealAmount() { return healAmount; }
    public void setHealAmount(Integer healAmount) { this.healAmount = healAmount; }

    public boolean isOwned() { return isOwned; }
    public void setOwned(boolean owned) { isOwned = owned; }

    public boolean isEquipped() { return isEquipped; }
    public void setEquipped(boolean equipped) { isEquipped = equipped; }

    public String getIcon() { return icon; }
    public void setIcon(String icon) { this.icon = icon; }

    public int getBuyPrice() { return buyPrice; }
    public void setBuyPrice(int buyPrice) { this.buyPrice = buyPrice; }

    public int getSellPrice() { return sellPrice; }
    public void setSellPrice(int sellPrice) { this.sellPrice = sellPrice; }

    @Override
    public String toString() {
        return "Item{" +
                "name='" + name + '\'' +
                ", description='" + description + '\'' +
                ", type='" + type + '\'' +
                ", rarity='" + rarity + '\'' +
                ", damage=" + damage +
                ", defense=" + defense +
                ", attackSpeed=" + attackSpeed +
                ", healAmount=" + healAmount +
                ", buyPrice=" + buyPrice +
                ", sellPrice=" + sellPrice +
                ", icon='" + icon + '\'' +
                ", isOwned=" + isOwned +
                ", isEquipped=" + isEquipped +
                '}';
    }

}

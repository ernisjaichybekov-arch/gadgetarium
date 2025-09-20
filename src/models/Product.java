package models;

import enums.Category;
import enums.KeyCharacter;

import java.util.Arrays;
import java.util.List;
import java.util.Map;

public class Product {
    private Long id;
    private Category category;
    private String name;
    private List<Map<KeyCharacter, String>> characters;
    private double price;

    public Product(Long id, Category category, String name, List<Map<KeyCharacter, String>> characters, double price) {
        this.id = id;
        this.category = category;
        this.name = name;
        this.characters = characters;
        this.price = price;
    }

    public Long getId() {
        return id;
    }

    public Category getCategory() {
        return category;
    }

    public String getName() {
        return name;
    }

    public List<Map<KeyCharacter, String>> getCharacters() {
        return characters;
    }

    public double getPrice() {
        return price;
    }

    public void setCharacters(List<Map<KeyCharacter, String>> characters) {
        this.characters = characters;
    }

    public void setPrice(double price) {
        this.price = price;
    }

    @Override
    public String toString() {
        return "Product{" +
                "id=" + id +
                ", category=" + category +
                ", name='" + name + '\'' +
                ", characters=" + characters +
                ", price=" + price;
    }

}
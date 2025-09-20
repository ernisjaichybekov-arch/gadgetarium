package service.impl;

import enums.KeyCharacter;
import models.Product;
import service.ProductService;

import java.util.*;
import java.util.stream.Collectors;

public class ProductServiceImpl implements ProductService {
    private List<Product> products = new ArrayList<>();

    @Override
    public void saveProduct(Product product) {
        products.add(product);
    }

    @Override
    public void updateProduct(Long id, Product updatedProduct) {
        for (int i = 0; i < products.size(); i++) {
            if (products.get(i).getId().equals(id)) {
                products.set(i, updatedProduct);
                return;
            }
        }
    }

    @Override
    public Product getByIdProduct(Long id) {
        return products.stream()
                .filter(p -> p.getId().equals(id))
                .findFirst()
                .orElse(null);
    }

    @Override
    public List<Product> searchByProductName(String name) {
        return products.stream()
                .filter(p -> p.getName().toLowerCase().contains(name.toLowerCase()))
                .collect(Collectors.toList());
    }

    @Override
    public List<Product> filterByCharacter(KeyCharacter key, String value) {
        return products.stream()
                .filter(p -> p.getCharacters().stream()
                        .anyMatch(map -> value.equalsIgnoreCase(map.get(key))))
                .collect(Collectors.toList());
    }

    @Override
    public List<Product> sortByCharacter(KeyCharacter key) {
        return products.stream()
                .sorted(Comparator.comparing(p -> p.getCharacters().stream()
                        .map(map -> map.get(key))
                        .filter(Objects::nonNull)
                        .findFirst()
                        .orElse("")))
                .collect(Collectors.toList());
    }

    @Override
    public void deleteByProduct(Long id) {
        products.removeIf(p -> p.getId().equals(id));
    }

    @Override
    public List<Product> getAllProduct() {
        return products;
    }

    @Override
    public void deleteCharacterByKeyName(Long productId, KeyCharacter key) {
        Product product = getByIdProduct(productId);
        if (product != null) {
            product.getCharacters().forEach(map -> map.remove(key));
        }
    }

    @Override
    public void deleteAllCharacters(Long productId) {
        Product product = getByIdProduct(productId);
        if (product != null) {
            product.getCharacters().forEach(Map::clear);
        }
    }
}
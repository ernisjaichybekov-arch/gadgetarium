import enums.Category;
import enums.KeyCharacter;
import models.Product;
import service.ProductService;
import service.impl.ProductServiceImpl;

import java.util.*;

public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        ProductService productService = new ProductServiceImpl();

        while (true) {
            System.out.println("\n==== Gadgetarium Menu ====");
            System.out.println("1. Save Product");
            System.out.println("2. Update Product");
            System.out.println("3. Get Product By Id");
            System.out.println("4. Search Product By Name");
            System.out.println("5. Filter By Character");
            System.out.println("6. Sort By Character");
            System.out.println("7. Delete Product By Id");
            System.out.println("8. Get All Products");
            System.out.println("9. Delete Character By Key");
            System.out.println("10. Delete All Characters");
            System.out.println("0. Exit");
            System.out.print("Танданыз: ");
            int choice = sc.nextInt();

            switch (choice) {
                case 1 -> {
                    System.out.print("ID: ");
                    Long id = sc.nextLong();
                    sc.nextLine();

                    System.out.print("Name: ");
                    String name = sc.nextLine();

                    System.out.print("Category (PHONE, LAPTOP, SMART_WATCH): ");
                    Category category = Category.valueOf(sc.nextLine().toUpperCase());

                    System.out.print("Price: ");
                    double price = sc.nextDouble();
                    sc.nextLine();

                    Map<KeyCharacter, String> charMap = new HashMap<>();
                    System.out.println("Характеристикаларды кошуу (CPU=..., RAM=..., stop жазса токтойт):");
                    while (true) {
                        String line = sc.nextLine();
                        if (line.equalsIgnoreCase("stop")) break;
                        String[] parts = line.split("=");
                        if (parts.length == 2) {
                            try {
                                KeyCharacter key = KeyCharacter.valueOf(parts[0].toUpperCase());
                                charMap.put(key, parts[1]);
                            } catch (IllegalArgumentException e) {
                                System.out.println("Мындай KeyCharacter жок!");
                            }
                        }
                    }

                    Product product = new Product(id, category, name, List.of(charMap), price);
                    productService.saveProduct(product);
                    System.out.println("Product сакталды!");
                }
                case 2 -> {
                    System.out.print("Кайсы Product'ти update кылабыз? (id): ");
                    Long id = sc.nextLong();
                    sc.nextLine();

                    System.out.print("Жаңы атын жазыңыз: ");
                    String newName = sc.nextLine();

                    System.out.print("Жаңы категориясын жазыңыз (PHONE, LAPTOP, SMART_WATCH): ");
                    Category newCat = Category.valueOf(sc.nextLine().toUpperCase());

                    System.out.print("Жаңы баасын жазыңыз: ");
                    double newPrice = sc.nextDouble();
                    sc.nextLine();

                    Product old = productService.getByIdProduct(id);
                    if (old != null) {
                        Product updated = new Product(id, newCat, newName, old.getCharacters(), newPrice);
                        productService.updateProduct(id, updated);
                        System.out.println("Update болду!");
                    } else {
                        System.out.println("Мындай ID жок!");
                    }
                }
                case 3 -> {
                    System.out.print("Id жазыңыз: ");
                    Long id = sc.nextLong();
                    System.out.println(productService.getByIdProduct(id));
                }
                case 4 -> {
                    System.out.print("Name издөө үчүн жазыңыз: ");
                    String name = sc.nextLine();
                    productService.searchByProductName(name).forEach(System.out::println);
                }
                case 5 -> {
                    System.out.print("Key (CPU, RAM, STORAGE, COLOR...): ");
                    KeyCharacter key = KeyCharacter.valueOf(sc.nextLine().toUpperCase());
                    System.out.print("Value: ");
                    String value = sc.nextLine();
                    productService.filterByCharacter(key, value).forEach(System.out::println);
                }
                case 6 -> {
                    System.out.print("Key боюнча сорттойбуз (CPU, RAM, STORAGE...): ");
                    KeyCharacter key = KeyCharacter.valueOf(sc.nextLine().toUpperCase());
                    productService.sortByCharacter(key).forEach(System.out::println);
                }
                case 7 -> {
                    System.out.print("Id жазыңыз: ");
                    Long id = sc.nextLong();
                    productService.deleteByProduct(id);
                    System.out.println("Product өчүрүлдү!");
                }
                case 8 -> {
                    productService.getAllProduct().forEach(System.out::println);
                }
                case 9 -> {
                    System.out.print("Product Id: ");
                    Long id = sc.nextLong();
                    sc.nextLine();
                    System.out.print("Key жазыңыз (CPU, RAM...): ");
                    KeyCharacter key = KeyCharacter.valueOf(sc.nextLine().toUpperCase());
                    productService.deleteCharacterByKeyName(id, key);
                    System.out.println("Характеристика өчүрүлдү!");
                }
                case 10 -> {
                    System.out.print("Product Id: ");
                    Long id = sc.nextLong();
                    productService.deleteAllCharacters(id);
                    System.out.println("Бардык характеристикалар өчүрүлдү!");
                }
                case 0 -> {
                    System.out.println("Программа токтоду.");
                    return;
                }
                default -> System.out.println("Мындай тандоо жок!");
            }

        }
    }
}
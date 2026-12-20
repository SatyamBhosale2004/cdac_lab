package com.demo.inventory;

import org.springframework.boot.CommandLineRunner;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.annotation.Bean;

import com.demo.inventory.entity.InventoryItem;
import com.demo.inventory.repository.InventoryRepository;


@SpringBootApplication
public class InventoryServiceApplication {

    public static void main(String[] args) {
        SpringApplication.run(InventoryServiceApplication.class, args);
    }

    // Add some inventory data on startup - then comment this bean
    @Bean
    CommandLineRunner sampleData(InventoryRepository repo) {
        return args -> {
            repo.save(new InventoryItem( "SKU-001", "Laptop", 50,50000));
            repo.save(new InventoryItem( "SKU-002", "Mouse",100, 500));
            repo.save(new InventoryItem( "SKU-003", "Keyboard",60, 450));
            repo.save(new InventoryItem( "SKU-004", "Monitor",70  ,8000));
            repo.save(new InventoryItem( "SKU-005", "Headphones",50, 600));   // out-of-stock
            System.out.println("Inventory seeded with 5 products");
        };
    }
    
    
}

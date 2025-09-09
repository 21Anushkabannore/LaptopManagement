package com.qsp.laptop;

import com.qsp.laptop.dao.LaptopDao;
import com.qsp.laptop.entity.Laptop;
import org.springframework.boot.CommandLineRunner;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.annotation.Bean;

import java.util.List;
import java.util.Scanner;

@SpringBootApplication
public class LaptopApplication {

    public static void main(String[] args) {
        SpringApplication.run(LaptopApplication.class, args);
    }

    @Bean
    public CommandLineRunner commandLineRunner(LaptopDao laptopDao) {
        return runner -> {
            Scanner sc = new Scanner(System.in);
            boolean running = true;

            while (running) {
                System.out.println("\n=== Laptop Management ===");
                System.out.println("1. Add Laptop");
                System.out.println("2. Find Laptop by ID");
                System.out.println("3. Fetch All Laptops");
                System.out.println("4. Update Laptop Price");
                System.out.println("5. Delete Laptop");
                System.out.println("6. Exit");
                System.out.print("Choose option: ");

                int choice = sc.nextInt();
                sc.nextLine();

                switch (choice) {
                    case 1 -> {
                        System.out.print("Enter ID: ");
                        int id = sc.nextInt(); sc.nextLine();
                        System.out.print("Enter Brand: ");
                        String brand = sc.nextLine();
                        System.out.print("Enter Model: ");
                        String model = sc.nextLine();
                        System.out.print("Enter Price: ");
                        double price = sc.nextDouble();
                        System.out.print("Enter RAM (GB): ");
                        int ram = sc.nextInt();

                        Laptop laptop = new Laptop(id, brand, model, price, ram);
                        laptopDao.save(laptop);
                        System.out.println("Laptop Saved Successfully: " + laptop);
                    }
                    case 2 -> {
                        System.out.print("Enter Laptop ID: ");
                        int id = sc.nextInt();
                        Laptop laptop = laptopDao.findById(id);
                        if (laptop != null) {
                            System.out.println(" Found: " + laptop);
                        } else {
                            System.out.println("No Laptop found with ID " + id);
                        }
                    }
                    case 3 -> {
                        List<Laptop> laptops = laptopDao.fetchAll();
                        System.out.println("\n=== All Laptops ===");
                        laptops.forEach(System.out::println);
                    }
                    case 4 -> {
                        System.out.print("Enter Laptop ID: ");
                        int id = sc.nextInt();
                        System.out.print("Enter New Price: ");
                        double newPrice = sc.nextDouble();
                        laptopDao.updatePrice(id, newPrice);
                        System.out.println(" Price updated successfully!");
                    }
                    case 5 -> {
                        System.out.print("Enter Laptop ID to delete: ");
                        int id = sc.nextInt();
                        laptopDao.delete(id);
                        System.out.println(" Laptop deleted successfully!");
                    }
                    case 6 -> {
                        running = false;
                        System.out.println("Exiting Laptop Management. Goodbye!");
                    }
                    default -> System.out.println("Invalid Choice! Try again.");
                }
            }
        };
    }
}

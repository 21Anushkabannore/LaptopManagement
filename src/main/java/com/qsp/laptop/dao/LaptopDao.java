package com.qsp.laptop.dao;

import com.qsp.laptop.entity.Laptop;
import java.util.List;

public interface LaptopDao {
    void save(Laptop laptop);
    Laptop findById(int id);
    List<Laptop> fetchAll();
    void updatePrice(int id, double newPrice);
    void delete(int id);
}

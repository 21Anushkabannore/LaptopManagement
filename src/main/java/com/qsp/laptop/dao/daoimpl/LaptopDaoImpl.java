package com.qsp.laptop.dao.daoimpl;

import com.qsp.laptop.dao.LaptopDao;
import com.qsp.laptop.entity.Laptop;
import jakarta.persistence.EntityManager;
import jakarta.persistence.Query;
import jakarta.transaction.Transactional;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public class LaptopDaoImpl implements LaptopDao {

    private final EntityManager entityManager;

    @Autowired
    public LaptopDaoImpl(EntityManager entityManager) {
        this.entityManager = entityManager;
    }

    @Override
    @Transactional
    public void save(Laptop laptop) {
        entityManager.merge(laptop);
    }

    @Override
    public Laptop findById(int id) {
        return entityManager.find(Laptop.class, id);
    }

    @Override
    public List<Laptop> fetchAll() {
        Query query = entityManager.createQuery("SELECT l FROM Laptop l");
        return query.getResultList();
    }

    @Override
    @Transactional
    public void updatePrice(int id, double newPrice) {
        Laptop laptop = entityManager.find(Laptop.class, id);
        if (laptop != null) {
            laptop.setPrice(newPrice);
            entityManager.merge(laptop);
            System.out.println("Updated Price for Laptop ID: " + id);
        } else {
            System.out.println("Laptop not found with ID " + id);
        }
    }

    @Override
    @Transactional
    public void delete(int id) {
        Laptop laptop = entityManager.find(Laptop.class, id);
        if (laptop != null) {
            entityManager.remove(laptop);
            System.out.println("Deleted Laptop with ID: " + id);
        } else {
            System.out.println("No Laptop found with ID " + id);
        }
    }
}

package com.pluralsight.NorthwindTradersAPI.dao;

import com.pluralsight.NorthwindTradersAPI.model.Product;

import java.util.List;

public interface ProductDao {

    // (C)RUD - Create
    Product add(Product product);

    // C(R)UD - Read
    List<Product> getAll();

    List<Product> findByName(String productName);

    Product findById(int productId);

    // CR(U)D - Update
    Product updateById(int productId, Product product);

    // CRU(D) - Delete
    void deleteById(int productId);

}
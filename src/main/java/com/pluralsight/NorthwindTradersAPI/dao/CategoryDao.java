package com.pluralsight.NorthwindTradersAPI.dao;

import com.pluralsight.NorthwindTradersAPI.model.Category;

import java.util.List;

public interface CategoryDao {

    // (C)RUD - Create
    Category add(Category category);

    // C(R)UD - Read
    List<Category> getAll();

    Category findById(int categoryID);

    List<Category> findByName(String categoryName);

    // CR(U)D - Update
    Category updateById(int categoryId, Category category);

    // CRU(D) - Delete
    void deleteById(int categoryId);
}

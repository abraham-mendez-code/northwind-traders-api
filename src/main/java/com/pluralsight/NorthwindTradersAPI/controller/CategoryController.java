package com.pluralsight.NorthwindTradersAPI.controller;

import com.pluralsight.NorthwindTradersAPI.dao.CategoryDao;
import com.pluralsight.NorthwindTradersAPI.model.Category;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Qualifier;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;

import java.util.ArrayList;
import java.util.List;

@RestController
public class CategoryController {

    @Autowired
    @Qualifier("jdbcCategoryDao")
    CategoryDao categoryDao;

    // This is a post mapping it will respond to a post request.
    @PostMapping("/categories")
    @ResponseStatus(value = HttpStatus.CREATED)
    public Category add(@RequestBody Category category) {
        return categoryDao.add(category);
    }

    @GetMapping("/categories")
    public List<Category> getAll() {

        return categoryDao.getAll();

    }

    @GetMapping("/categories/")
    public List<Category> find(@RequestParam(required = false) Integer id,
                               @RequestParam(required = false) String name) {

        List<Category> categories = new ArrayList<>();

        if(id != null) categories.add(categoryDao.findById(id));
        if(name !=null) categories.addAll(categoryDao.findByName(name));

        // If the list is still empty, default to getting all categories
        if (categories.isEmpty()) categories.addAll(categoryDao.getAll());
        return categories;
    }

    @PutMapping("/categories/{id}")
    @ResponseStatus(value = HttpStatus.CREATED)
    public Category update(@PathVariable int id,
                          @RequestBody Category category) {

        return categoryDao.updateById(id, category);

    }

    @DeleteMapping("/categories/{id}")
    @ResponseStatus(value = HttpStatus.NO_CONTENT)
    public void deleteById(@PathVariable int id) {

        categoryDao.deleteById(id);

    }

}

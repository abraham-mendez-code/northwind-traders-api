package com.pluralsight.NorthwindTradersAPI.controller;

import com.pluralsight.NorthwindTradersAPI.dao.ProductDao;
import com.pluralsight.NorthwindTradersAPI.model.Product;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Qualifier;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;

import java.util.ArrayList;
import java.util.List;

@RestController
public class ProductController {

    @Autowired
    @Qualifier("jdbcProductDao")
    ProductDao productDao;

    // This is a post mapping it will respond to a post request.
    @PostMapping("/products")
    @ResponseStatus(value = HttpStatus.CREATED)
    public Product add(@RequestBody Product product) {
        return productDao.add(product);
    }

    @GetMapping("/products")
    public List<Product> getAll(){

        return productDao.getAll();

    }

    @GetMapping("/products/")
    public List<Product> find(@RequestParam (required = false) Integer id,
                              @RequestParam(required = false) String name){
        List<Product> products = new ArrayList<>();

        if (id != null) products.add(productDao.findById(id));
        if (name != null) products.addAll(productDao.findByName(name));

        // If all request params are null, default to getting all products
        if (products.isEmpty()) products.addAll(productDao.getAll());
        return products;
    }

    @PutMapping("/products/{id}")
    @ResponseStatus(value = HttpStatus.CREATED)
    public Product update(@PathVariable int id,
                          @RequestBody Product product) {

        return productDao.updateById(id, product);

    }

    @DeleteMapping("/products/{id}")
    @ResponseStatus(value = HttpStatus.NO_CONTENT)
    public void deleteById(@PathVariable int id) {

        productDao.deleteById(id);

    }

}

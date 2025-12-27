package com.examly.springapp.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.examly.springapp.model.Category;
import com.examly.springapp.model.Product;
import com.examly.springapp.model.Warehouse;
import com.examly.springapp.repository.CategoryRepo;
import com.examly.springapp.repository.ProductRepo;

@RestController
@RequestMapping("/api/products")
public class ProductController {
    @Autowired
    private ProductRepo repo;
    @Autowired
    private CategoryRepo categoryRepo;
    @PostMapping
    public ResponseEntity<Product> createProduct(@RequestBody Product product){
        try{
            int categoryId = product.getCategory().getId();
            Category category = categoryRepo.findById(categoryId).orElse(null);
            product.setCategory(category);
            
            return new ResponseEntity<>(repo.save(product),HttpStatus.CREATED);
        }catch(Exception e){
            return new ResponseEntity<>(null,HttpStatus.INTERNAL_SERVER_ERROR);
        }

    }
    @DeleteMapping("/{id}")
    public void delteProduct(@PathVariable int id){
        //njk
    } 
    @GetMapping
    public ResponseEntity<List<Product>> getAllProduct(){
        List<Product> product=repo.findAll();
        return ResponseEntity.status(HttpStatus.OK).body(product);
    }
    @GetMapping("/{id}") 
    public ResponseEntity<Product> getProductWithId(@PathVariable int id){
        return ResponseEntity.status(HttpStatus.OK).body(repo.findById(id).orElse(null));
    }
    @PutMapping("/{id}")
public ResponseEntity<Product> updateProduct(
        @PathVariable int id,
        @RequestBody Product product) {
        Product existing = repo.findById(id).orElse(null);
        if(existing == null){
            return ResponseEntity.status(404).build();
        }
        existing.setProductName(product.getProductName());
        existing.setDescription(product.getDescription());
        if(product.getCategory()!=null)
            existing.setCategory(product.getCategory());
        repo.save(existing);
        return ResponseEntity.status(200).body(existing);
}


    @GetMapping("/category/{categoryName}")
    public ResponseEntity<List<Product>> getProductsByCategory(
            @PathVariable String categoryName) {
        return ResponseEntity.ok(repo.findByCategory_CategoryName(categoryName));
    }

    @GetMapping("/name/{name}")
public ResponseEntity<?> getProductByName(@PathVariable String name) {

    List<Product> products = repo.findByProductName(name);

    if (products.isEmpty()) {
        return ResponseEntity
            .status(HttpStatus.NOT_FOUND)
            .body("No products found with name: " + name);
    }
    return ResponseEntity.ok(products);
}


}

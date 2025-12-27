package com.examly.springapp.controller;

import java.util.List;


import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.http.HttpStatus;

import com.examly.springapp.repository.CategoryRepo;
import com.examly.springapp.model.Category;
@RestController
@RequestMapping("/api/categories")
public class CategoryController {
    @Autowired
    private CategoryRepo repo;
    @PostMapping
    public ResponseEntity<Category> createCategory(@RequestBody Category category){
        try{
            repo.save(category);
            return new ResponseEntity<>(category,HttpStatus.CREATED);
        }catch(Exception e){
            return new ResponseEntity<>(null,HttpStatus.INTERNAL_SERVER_ERROR);
        }

    }
    @GetMapping
    public ResponseEntity<List<Category>> getCategory(){
        List<Category> category = repo.findAll();
        if (category.isEmpty()) {
            return ResponseEntity.noContent().build();
        }
        return new ResponseEntity<>(repo.findAll(),HttpStatus.OK);
    }

    @GetMapping("/{id}")
    public ResponseEntity<Category> getCategoryWithId(@PathVariable int id){
        Category category = repo.findById(id).orElse(null);
        if (category == null) {
            return ResponseEntity.noContent().build();
        }
        return new ResponseEntity<>(category,HttpStatus.OK);
    }

    @GetMapping("/page/{offset}/{page}")
    public Page<Category>getCategory(@PathVariable("offset") int page,@PathVariable("page") int size){
        Pageable pageable=PageRequest.of(page,size);
        return repo.findAll(pageable);
    }
    @PutMapping("/{id}")
    public ResponseEntity<Category> updateCategory(@PathVariable int id,@RequestBody Category category){
        Category existing=repo.findById(id).orElse(null);
        if(existing == null)
            return new ResponseEntity<>(null,HttpStatus.NOT_FOUND);
        existing.setCategoryName(category.getCategoryName());
        repo.save(existing);
        return new ResponseEntity<>(existing,HttpStatus.OK);

    }
    @DeleteMapping("/{id}")
    public void deleteCategory(@PathVariable int id){
        //comment
    }
}

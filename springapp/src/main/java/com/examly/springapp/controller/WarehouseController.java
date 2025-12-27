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

import com.examly.springapp.model.Product;
import com.examly.springapp.model.Warehouse;
import com.examly.springapp.repository.WarehouseRepo;

@RestController
@RequestMapping("/api/warehouses")
public class WarehouseController {
    @Autowired
    private WarehouseRepo repo;
    @PostMapping
    public ResponseEntity<Warehouse> createProduct(@RequestBody Warehouse warehouse){
        try{
            repo.save(warehouse);
            return new ResponseEntity<>(warehouse,HttpStatus.CREATED);
        }catch(Exception e){
            return new ResponseEntity<>(null,HttpStatus.INTERNAL_SERVER_ERROR);
        }

    }
    @DeleteMapping("/{id}")
    public void delteProduct(@PathVariable int id){
        //njk
    } 
     @GetMapping
    public ResponseEntity<List<Warehouse>> getAllProduct(){
        List<Warehouse> warehouse=repo.findAll();
        return ResponseEntity.status(HttpStatus.OK).body(warehouse);
    }
    @GetMapping("/{id}") 
    public ResponseEntity<Warehouse> getProductWithId(@PathVariable int id){
        return ResponseEntity.status(HttpStatus.OK).body(repo.findById(id).orElse(null));
    }
    @PutMapping("/{id}")
    public ResponseEntity<Warehouse> updateProduct(@PathVariable int id,@RequestBody Warehouse warehouse){
        Warehouse existing = repo.findById(id).orElse(null);
        existing.setName(warehouse.getName());
        existing.setLocation(warehouse.getLocation());
        repo.save(existing);
        return ResponseEntity.status(HttpStatus.OK).body(existing);
    }
    @GetMapping("/location/{location}")
    public ResponseEntity<?> getWarehousesByLocation(@PathVariable String location) {
        List<Warehouse> warehouses = repo.findByLocation(location);

        if (warehouses.isEmpty()) {
            return ResponseEntity
                .status(HttpStatus.NO_CONTENT)
                .body("No warehouses found at location: " + location);
        }

        return ResponseEntity.ok(warehouses);
    }

    @GetMapping("/location/{location}/name/{name}")
    public ResponseEntity<List<Warehouse>> getByLocationAndName(
            @PathVariable String location,
            @PathVariable String name) {
        return ResponseEntity.ok(
            repo.findByLocationAndName(location, name)
        );
    }

}


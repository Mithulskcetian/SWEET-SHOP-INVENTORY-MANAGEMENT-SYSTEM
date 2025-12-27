package com.examly.springapp.repository;
import com.examly.springapp.model.Warehouse;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;
@Repository
public interface WarehouseRepo extends JpaRepository<Warehouse, Integer> {

    List<Warehouse> findByLocation(String location);

    List<Warehouse> findByLocationAndName(String location, String name);
}

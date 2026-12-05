package com.example.Wedding.Controller;

import java.util.List;

import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.example.Wedding.Model.WeddingEntity;
import com.example.Wedding.Services.WeddingServices;
@CrossOrigin(origins = "*")
@RestController
@RequestMapping("/api/Wedding-Packages")

public class WeddingController {

    private final WeddingServices service;

    public WeddingController(WeddingServices service) {
        this.service = service;
    }

    @PostMapping
    public WeddingEntity addWedding(@RequestBody WeddingEntity Wedding) {
        return service.addWedding(Wedding);
    }

    @GetMapping
    public List<WeddingEntity> getWedding() {
        return service.getAllWedding();
    }

    @GetMapping("/{id}")
    public WeddingEntity getbyid(@PathVariable int id) {
        return service.getWeddingById(id);
    }

    @PutMapping("/{id}")
    public WeddingEntity updateWedding(
            @PathVariable int id,
            @RequestBody WeddingEntity Wedding) {
        return service.updateWedding(id, Wedding);
    }

    @DeleteMapping("/{id}")
    public String deleteWedding(@PathVariable int id) {
        service.deleteWeddingById(id);
        return "Deleted successfully";
    }
}

    


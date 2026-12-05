package com.example.Wedding.DAO;

import java.util.List;

import org.springframework.stereotype.Component;

import com.example.Wedding.Model.WeddingEntity;
import com.example.Wedding.Repository.WeddingRepository;

@Component

public class WeddingDAO {
    
     private final WeddingRepository repository;

    public WeddingDAO(WeddingRepository repository) {
        this.repository = repository;
    }

    public WeddingEntity saveWedding(WeddingEntity Wedding) {
        return repository.save(Wedding);
    }

    public List<WeddingEntity> getAllWeddings() {
        return repository.findAll();
    }

    public WeddingEntity getWeddingById(int id) {
        return repository.findById(id).orElseThrow();
    }

   

    public WeddingEntity updateWedding(int id, WeddingEntity Wedding) {

    WeddingEntity oldData = repository.findById(id).orElseThrow();

    oldData.setPackageName(Wedding.getPackageName());
    oldData.setVenueType(Wedding.getVenueType());
    oldData.setDecorationType(Wedding.getDecorationType());
    oldData.setGuestCapacity(Wedding.getGuestCapacity());
    oldData.setCateringCost(Wedding.getCateringCost());
    oldData.setDecorationCost(Wedding.getDecorationCost());
    oldData.setTotalPackagePrice(Wedding.getTotalPackagePrice());
    return repository.save(oldData);
}

    public void deleteWedding(int id) {
        repository.deleteById(id);
    }
}

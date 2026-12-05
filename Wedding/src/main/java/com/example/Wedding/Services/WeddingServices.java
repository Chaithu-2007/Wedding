package com.example.Wedding.Services;

import java.util.List;

import org.springframework.stereotype.Service;

import com.example.Wedding.DAO.WeddingDAO;
import com.example.Wedding.Model.WeddingEntity;

@Service

public class WeddingServices {

     private final WeddingDAO dao;

    public WeddingServices(WeddingDAO dao) {
        this.dao = dao;
    }

    public WeddingEntity addWedding(WeddingEntity Wedding) {
        return dao.saveWedding(Wedding);
    }

    public List<WeddingEntity> getAllWedding() {
        return dao.getAllWeddings();
    }

    public WeddingEntity getWeddingById(int id) {
        return dao.getWeddingById(id);
    }

    public WeddingEntity updateWedding(int id, WeddingEntity Wedding) {
        return dao.updateWedding(id, Wedding);
    }

    public void deleteWeddingById(int id) {
        dao.deleteWedding(id);
    }
}

    



package com.example.Wedding.Repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.example.Wedding.Model.WeddingEntity;

public interface WeddingRepository extends JpaRepository<WeddingEntity, Integer> {

   

}

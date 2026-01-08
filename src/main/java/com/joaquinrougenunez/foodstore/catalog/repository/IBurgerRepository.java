package com.joaquinrougenunez.foodstore.catalog.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.joaquinrougenunez.foodstore.catalog.model.Burger;

@Repository
public interface IBurgerRepository extends JpaRepository<Burger, Long>{
	
}

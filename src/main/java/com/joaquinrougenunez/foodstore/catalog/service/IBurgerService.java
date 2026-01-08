package com.joaquinrougenunez.foodstore.catalog.service;

import java.util.List;

import com.joaquinrougenunez.foodstore.catalog.dto.UpdateBurgerDto;
import com.joaquinrougenunez.foodstore.catalog.model.Burger;

public interface IBurgerService {

	public List<Burger> getAllBurgers();
	public Burger getBurgerById(Long id);
	public Burger createBurger(Burger burger);
	public void deleteBurger(Long id);
	public Burger updateBurger(Long id,UpdateBurgerDto newData);
}

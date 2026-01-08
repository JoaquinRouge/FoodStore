package com.joaquinrougenunez.foodstore.catalog.service;

import com.joaquinrougenunez.foodstore.catalog.dto.UpdateBurgerDto;
import com.joaquinrougenunez.foodstore.catalog.model.Burger;
import com.joaquinrougenunez.foodstore.catalog.repository.IBurgerRepository;
import java.util.List;

import org.springframework.stereotype.Service;

@Service
public class BurgerService implements IBurgerService {

	public static final String BURGER_NOT_FOUND_MSG = "Burger not found.";
	
	private IBurgerRepository burgerRepository;
	
	public BurgerService(IBurgerRepository burgerRepository) {
		this.burgerRepository = burgerRepository;
	}
	
	@Override
	public List<Burger> getAllBurgers() {
		return burgerRepository.findAll();
	}

	@Override
	public Burger getBurgerById(Long id) {
		return burgerRepository.findById(id).orElseThrow(
				()-> new IllegalArgumentException(BurgerService.BURGER_NOT_FOUND_MSG)
			);
	}

	@Override
	public Burger createBurger(Burger burger) {
		return burgerRepository.save(burger);
	}

	@Override
	public void deleteBurger(Long id) {
		if(!burgerRepository.existsById(id)) {
			throw new IllegalArgumentException(BurgerService.BURGER_NOT_FOUND_MSG);
		}
		
		burgerRepository.deleteById(id);
	}

	@Override
	public Burger updateBurger(Long id, UpdateBurgerDto newData) {

		Burger burger = getBurgerById(id);
		
		burger.setName(newData.getName());
		burger.setDescription(newData.getDescription());
		burger.setPrice(newData.getPrice());
		
		return burgerRepository.save(burger);
	}

}

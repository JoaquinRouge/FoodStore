package com.joaquinrougenunez.foodstore.catalog.controller;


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

import com.joaquinrougenunez.foodstore.catalog.dto.UpdateBurgerDto;
import com.joaquinrougenunez.foodstore.catalog.model.Burger;
import com.joaquinrougenunez.foodstore.catalog.service.IBurgerService;

@RestController
@RequestMapping("/api/burger")
public class BurgerController {

	private IBurgerService burgerService;
	
	public BurgerController(IBurgerService burgerService) {
		this.burgerService = burgerService;
	}
	
	@PostMapping()
	public ResponseEntity<?> createBurger(@RequestBody Burger burger){
		try {
			return ResponseEntity.status(HttpStatus.CREATED).body(burgerService.createBurger(burger));
		}catch(IllegalArgumentException e) {
			return ResponseEntity.status(HttpStatus.BAD_REQUEST).body(e.getMessage());
		}
	}
	
	@GetMapping()
	public ResponseEntity<?> getAllBurgers(){
		return ResponseEntity.status(HttpStatus.OK).body(burgerService.getAllBurgers());
	}
	
	@GetMapping("/{id}")
	public ResponseEntity<?> getBurgerById(@PathVariable Long id){
		try {
			return ResponseEntity.status(HttpStatus.OK).body(burgerService.getBurgerById(id));
		}catch(IllegalArgumentException e) {
			return ResponseEntity.status(HttpStatus.NOT_FOUND).body(e.getMessage());
		}
	}
	
	@DeleteMapping("/{id}")
	public ResponseEntity<?> deleteBurger(@PathVariable Long id){
		try {
			burgerService.deleteBurger(id);
			return ResponseEntity.status(HttpStatus.NO_CONTENT).build();
		}catch(IllegalArgumentException e) {
			return ResponseEntity.status(HttpStatus.NOT_FOUND).body(e.getMessage());
		}
	}

	@PutMapping("/{id}")
	public ResponseEntity<?> updateBurger(@PathVariable Long id, @RequestBody UpdateBurgerDto data){
		try {
			return ResponseEntity.status(HttpStatus.OK).body(burgerService.updateBurger(id, data));
		}catch(IllegalArgumentException e) {
			return ResponseEntity.status(HttpStatus.BAD_REQUEST).body(e.getMessage());
		}
	}
	
}

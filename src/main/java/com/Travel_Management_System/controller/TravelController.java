package com.Travel_Management_System.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PatchMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import com.Travel_Management_System.entity.Travel;
import com.Travel_Management_System.service.TravelService;

import jakarta.validation.Valid;

@RestController
@RequestMapping("/travels")
public class TravelController {
@Autowired
TravelService travelService;
	@PostMapping
	public Object insertData(@Valid @RequestBody Travel travel,BindingResult result) {
		if(result.hasErrors()) {
			return result.getAllErrors();
		}
		else {
		return travelService.insertData(travel);
	}
	}		
	@GetMapping
	public Object fetchById(@RequestParam int id) {
		return travelService.fetchById(id);
	}
	@GetMapping("/all")
	public Object fetchAll() {
		return travelService.fetchAll();
	}
	@PutMapping("/{id}")
	public String putUpdate(@PathVariable int id,@RequestBody Travel travel) {
		return travelService.putUpdate(travel);
	}
	@PatchMapping("/{id}")
	public String patchUpdate(@PathVariable int id,@RequestBody Travel travel) {
		return travelService.putUpdate(travel);
	}
	@DeleteMapping
	public String deleteById(@RequestParam int id) {
		return travelService.deleteById(id);
	}
	@DeleteMapping("/all")
	public String deleteAll() {
		return travelService.deleteAll();
	}
	@PostMapping("/all")
	public String insertAll(@RequestBody List<Travel> travel) {
		return travelService.insertAll(travel);
	}
	
}

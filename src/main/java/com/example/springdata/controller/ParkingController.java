package com.example.springdata.controller;

import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RestController;

import com.example.springdata.Entity.Parking;
import com.example.springdata.Repository.ParkingRepo;

@RestController
public class ParkingController {

	private static ParkingRepo repo;
	
	public ParkingController(ParkingRepo repo)
	{
		this.repo = repo;
	}
	
	//save operation
	@PostMapping("/save")
	public Parking save(@RequestBody Parking park)
	{
		repo.save(park);
		return park;
	}
}

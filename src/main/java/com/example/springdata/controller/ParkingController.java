package com.example.springdata.controller;

import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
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
	//retrive all operation
	@GetMapping("/")
	public List<Parking> retriveAll()
	{
		return repo.findAll();
	}
	//only retrive availabe
	@GetMapping("/available")
	public List<Parking> retriveOnlyAvailabe()
	{
		List<Parking> ans = new ArrayList<>();
		List<Parking> data =  repo.findAll();
		for(Parking entry : data)
		{
			if(entry.isFree())
			{
				ans.add(entry);
			}
		}
		return ans;
	}
	
	//perticular retrive
	@GetMapping("/zone/{id}")
	public Parking parking(@PathVariable int id)
	{
		Optional<Parking> data = repo.findById(id);
		if(data.isPresent())
		{
			return data.get();
		}
		return null;
	}
}
















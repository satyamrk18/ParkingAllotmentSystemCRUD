package com.example.springdata.Repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.example.springdata.Entity.Parking;

@Repository
public interface ParkingRepo extends JpaRepository<Parking, Integer> {
	

}

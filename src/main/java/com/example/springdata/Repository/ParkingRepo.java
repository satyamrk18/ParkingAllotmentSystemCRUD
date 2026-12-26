package com.example.springdata.Repository;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;

import com.example.springdata.Entity.Parking;

@Repository
public interface ParkingRepo extends JpaRepository<Parking, Integer> {
	
}

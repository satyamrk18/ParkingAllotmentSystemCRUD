package com.example.springdata.Entity;

import jakarta.persistence.Entity;
import jakarta.persistence.Id;

@Entity
public class Parking {

	@Id
	private int zoneId;
	private boolean free;
	private int total;

	public Parking()
	{
		
	}

	public Parking(int zoneId, boolean free, int total) {
		this.zoneId = zoneId;
		this.free = free;
		this.total = total;
	}

	public int getZoneId() {
		return zoneId;
	}

	public void setZoneId(int zoneId) {
		this.zoneId = zoneId;
	}

	public boolean isFree() {
		return free;
	}

	public void setFree(boolean free) {
		this.free = free;
	}

	public int getTotal() {
		return total;
	}

	public void setTotal(int total) {
		this.total = total;
	}
	
}

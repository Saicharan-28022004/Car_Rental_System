package com.controller;

import java.util.HashMap;
import java.util.HashSet;
import java.util.Map;
import java.util.Set;

import com.model.Car;
import com.model.Reservation;

public class CarRentaSystem {
	Set<Car> carset = new HashSet<Car>();
	Map<Integer, Car> reservation = new HashMap<Integer, Car>();

	int count = 1;
	

	public CarRentaSystem() {
		super();
		carset.add(new Car("AP07EB2511", "Ertiga", 2000, 7));
		carset.add(new Car("AP07EB2611", "Innova", 2200, 7));
		carset.add(new Car("AP07EB5548",  "Creta",  1500, 5));
		carset.add(new Car("AP07EB4501", "Dzire",  1000, 4));
		carset.add(new Car("AP07EB2354", "Baleno", 1000, 4));
		carset.add(new Car("AP07EB2256", "Swift",  1000, 4));
		carset.add(new Car("AP07EB1234", "Grand i10",  2000, 4));
		carset.add(new Car("AP07EB1452", "Tata Safari",  2500, 7));
		carset.add(new Car("AP07EB2255", "Tata Nexon",  1500, 5));
	}

	public void view(int seat) {

		for (Car x : carset) {
			if (x.getSeat() == seat) {
				System.out.println(x);
			}
		}
	}

	public void viewAll() {
		for (Car x : carset) {
			System.out.println(x);

		}
	}

	public void add(String carid, int revid) {
		for (Car car1 : carset) {
			if (car1.getId().equalsIgnoreCase(carid) && car1.isAvaiable() == true) {
				car1.setAvaiable(false);
				new Reservation(revid, car1);
				reservation.put(revid, car1);
				System.out.println("Reservation Completed Successfully");
				return;
			}

		}
		System.out.println("Car Not Available");
	}

	public void viewRev() {
		if (reservation.isEmpty()) {
			System.out.println("No Reservations Available");
			return;
		}

		for (Map.Entry<Integer, Car> entry : reservation.entrySet()) {
			System.out.println("Reservation Id = " + entry.getKey() + ", " + entry.getValue());
		}
	}

	public void cancelRev(Integer revid, String carid) {
		for (Car car1 : carset) {
			for (Map.Entry<Integer, Car> entry : reservation.entrySet()) {
				if (entry.getKey() == revid && entry.getValue().getId().equalsIgnoreCase(carid)) {
					car1.setAvaiable(true);
					reservation.remove(revid);
					System.out.println("Cancellation Completed Successfully");
					return;
				}
			}
		}

		System.out.println("not correct ");

	}

}

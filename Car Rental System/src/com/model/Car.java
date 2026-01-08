package com.model;

public class Car {
	private String id;
	private String model;
	private double price;
	private int seat;
	private boolean avaiable= true;
	
	public Car(String id, String model, double price,int seat) {
		super();
		this.id = id;
		this.model = model;
		this.price = price;
		this.seat=seat;
	}
	
	public String getId() {
		return id;
	}
	public void setId(String id) {
		this.id = id;
	}
	public String getModel() {
		return model;
	}
	public void setModel(String model) {
		this.model = model;
	}
	public double getPrice() {
		return price;
	}
	public void setPrice(double price) {
		this.price = price;
	}
	
	public int getSeat() {
		return seat;
	}

	public void setSeat(int seat) {
		this.seat = seat;
	}

	
	public boolean isAvaiable() {
		return avaiable;
	}

	public void setAvaiable(boolean avaiable) {
		this.avaiable = avaiable;
	}

	@Override
	public String toString() {
		return "Car [Id=" + id + ", Model=" + model + ", Price=" + price + ", Seat=" + seat + "]";
	}

	

	

}

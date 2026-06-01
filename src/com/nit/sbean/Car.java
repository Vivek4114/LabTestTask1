package com.nit.sbean;

public class Car {
	Engine engine;

	public void setEngine(Engine engine) {
		System.out.println("Car.setEngine()");
		this.engine = engine;
	}
	
	public void displaycardetails() {
		System.out.println("Car.displaycardetails()");
		System.out.println(engine.engineId);
		System.out.println(engine.milege);
	}
	
}

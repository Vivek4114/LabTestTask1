package com.nit.sbean;

public class Engine {
	int engineId;
	double milege;
	public void setEngineId(int engineId) {
		System.out.println("Engine.setEngineId()");
		
		this.engineId = engineId;
	}
	public void setMilege(double milege) {
		System.out.println("Engine.setMilege()");
		this.milege = milege;
	}
	
	

}

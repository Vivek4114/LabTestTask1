package com.nit.amain;

import org.springframework.context.support.FileSystemXmlApplicationContext;

import com.nit.sbean.Car;

public class displayCarDetails {
	public static void main(String[] args) {
		FileSystemXmlApplicationContext ctx = new FileSystemXmlApplicationContext("src/com/nit/config/appconfig.xml");
		 Car car =(Car)ctx.getBean("c");
		 car.displaycardetails();
	}

}

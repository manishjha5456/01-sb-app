package co.manish.boot.beans;

import java.util.Random;

import org.springframework.stereotype.Component;

@Component(value = "car")
public class Car {

	public Car() {
		System.out.println("constructor :: Car");
	}
	public void startJourney(){
		boolean carStatus= new Random().nextBoolean();
		if(carStatus) {
			System.out.println("Happy Journey  :)");
		}else {
			System.err.println("Journey Cancelled  :(");
		}
	}
}

package com.practice.demo.component;

import org.springframework.stereotype.Component;

//@Component
public class PetrolEngine implements Engine {
	public PetrolEngine() {
		System.out.println("PetrolEngine object created");
	}
//	
	@Override
	public void start() {
		System.out.println("Petrol engine started");
	}
}
//These are not Spring logging - they're plain System.out.print() statements inside the constructors. They execute when Spring creates the beans via constructor injection.

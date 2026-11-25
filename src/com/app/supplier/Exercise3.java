package com.app.supplier;
import java.time.LocalDateTime;
import java.util.function.*;
public class Exercise3 {
	
	public static void main(String[] args) {
		
		Supplier<String> currentDateAndTime = ()->"Current time: "+LocalDateTime.now();
		
		System.out.println(currentDateAndTime.get());
	}

}

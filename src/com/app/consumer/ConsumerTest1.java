package com.app.consumer;

import java.util.function.*;

public class ConsumerTest1 {

	
	public static void main(String[] args) {
		
		Consumer<String> obj  = str -> System.out.println(str);
		
		obj.accept("Indran");
		
		
		
	}
}

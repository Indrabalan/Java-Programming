package com.app.stream;

import java.util.OptionalDouble;
import java.util.stream.IntStream;

public class primitiveStream3 {
	
	public static void main(String []arg) {
		
		OptionalDouble num = IntStream.range(1, 11).average();
		
		
		System.out.println(num);
	}

}

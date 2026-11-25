package com.app.function;

import java.util.function.*;
public class Exercise5 {
	
	public static void main(String[] args) {
		
		Function<Integer,String> numberToMessage = num -> "Number is: "+num.toString();
		
		System.out.println(numberToMessage.apply(5));
		System.out.println(numberToMessage.apply(10));
		System.out.println(numberToMessage.apply(100));
	}

}

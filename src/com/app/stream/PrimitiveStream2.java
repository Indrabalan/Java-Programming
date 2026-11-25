package com.app.stream;

import java.util.stream.IntStream;

public class PrimitiveStream2 {

	public static void main(String[] args) {
//		int[] numbers = { 10, 20, 30, 40, 50 };
//
//		int result = Arrays.stream(numbers).sum();
//
//		System.out.println(result);

		int result = IntStream.range(1, 21).filter(n->n%2==0).sum();
		
		System.out.println(result);

	}

}

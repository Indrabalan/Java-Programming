package com.app.stream;

import java.util.*;
import java.util.stream.*;

public class LongStreamExercise {

	public static void main(String[] args) {
		// TODO Auto-generated method stub

		Long evenResult = LongStream.rangeClosed(1, 20).filter(n -> n % 2 == 0).map(n -> n).sum();

		System.out.println(evenResult);

		double oddResult = LongStream.rangeClosed(1, 20).filter(n -> n % 2 != 0).average().orElse(0.0);

		System.out.println(oddResult);

		// min and max

		LongSummaryStatistics result1 = LongStream.rangeClosed(1, 20).summaryStatistics();

		System.out.println("Min : " + result1.getMin());

		System.out.println("Max : " + result1.getMax());
		
		
	     LongStream r1 =	LongStream.rangeClosed(1, 5);
	     
	     System.out.println(r1.boxed().collect(Collectors.toList()));
	     
	     
	     
	     

	}

}

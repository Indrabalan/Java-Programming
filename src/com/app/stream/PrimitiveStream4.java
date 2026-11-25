package com.app.stream;

import java.util.*;
import java.util.stream.*;

public class PrimitiveStream4 {
	
	public static void main(String arg[]) {
		
		
		OptionalDouble result = IntStream.range(1,10).filter(n->n%2!=0).average();
		
		System.out.println(result.getAsDouble());
	}

}

package com.app.streamhigh;

import java.util.*;
import java.util.stream.*;

public class FlatMapwithStream {

	public static void main(String[] args) {
		// TODO Auto-generated method stub

		List<List<Integer>> numbers = Arrays.asList(Arrays.asList(1, 2, 3), Arrays.asList(4, 5),
				Arrays.asList(6, 7, 8));

		List<Integer> list = numbers.stream().flatMap(List::stream).filter(n->n%2==0).collect(Collectors.toList());
		
		System.out.println(list);

	}

}

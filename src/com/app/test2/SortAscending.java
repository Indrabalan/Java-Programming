package com.app.test2;

import java.util.*;

public class SortAscending {

	public static void main(String[] args) {
		// TODO Auto-generated method stub

		List<Integer> numList = Arrays.asList(50, 10, 30, 20);
		
		
		List<Integer> listAsc = numList.stream().sorted().toList();
		
		System.out.println(listAsc);
		
		
		List<Integer> listDesc = numList.stream().sorted(Comparator.reverseOrder()).toList();
		
		System.out.println(listDesc);

	}

}

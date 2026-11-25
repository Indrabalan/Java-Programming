package com.app.test2;

import java.util.Arrays;
import java.util.List;
import java.util.stream.Collectors;

public class FindTheNumberStarting {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		
		
		List<Integer> numList = Arrays.asList(10, 25, 15, 30, 100);
		
		List<Integer> findNum = numList.stream().map(String::valueOf).filter(n->n.startsWith("1")).map(Integer::valueOf).toList();
		
		System.out.println(findNum);
		
		
		

	}

}

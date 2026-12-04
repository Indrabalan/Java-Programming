package com.app.Calibo;

import java.util.*;
import java.util.LinkedList;

public class ReverseLinkedList {

	public static void main(String[] args) {
		// TODO Auto-generated method stub

		List<Integer> numbers = Arrays.asList(10, 20, 30, 40, 50);
		LinkedList<Integer> reversedNumbers = new LinkedList<>();

		numbers.forEach(reversedNumbers::addFirst);

		System.out.println(reversedNumbers);

	}

}

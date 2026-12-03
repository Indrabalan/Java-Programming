package com.app.collectionsForInterview;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.LinkedList;

public class ListComparison {

	public static void main(String[] args) {
		// TODO Auto-generated method stub

		ArrayList<Integer> arrayList = new ArrayList<>(Arrays.asList(10, 20, 30, 40, 50));

		LinkedList<Integer> linkedList = new LinkedList<>(Arrays.asList(10, 20, 30, 40, 50));

		// Get the element at index 2
		System.out.println(arrayList.get(2)); // 30, direct access
		System.out.println(linkedList.get(2)); // 30, follows node links

		// Add 5 at the beginning
		arrayList.add(0, 5); // Shifts 10, 20, 30, 40, and 50
		linkedList.addFirst(5); // Links a new node before 10

		System.out.println(arrayList); // [5, 10, 20, 30, 40, 50]
		System.out.println(linkedList); // [5, 10, 20, 30, 40, 50

	}

}

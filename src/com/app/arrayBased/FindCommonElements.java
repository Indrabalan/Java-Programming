package com.app.arrayBased;

import java.util.Arrays;

public class FindCommonElements {

	public static void main(String[] args) {
		// TODO Auto-generated method stub

		int[] a = { 1, 2, 3 };
		int[] b = { 2, 3, 4 };
		
		
		int[] result  =Arrays.stream(a).filter(n->Arrays.stream(b).anyMatch(x->x==n)).toArray();

		System.out.println(Arrays.toString(result));
	}

}

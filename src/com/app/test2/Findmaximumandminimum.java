package com.app.test2;

import java.util.Arrays;
import java.util.Comparator;
import java.util.List;

public class Findmaximumandminimum {

	public static void main(String[] args) {
		// TODO Auto-generated method stub

		List<Integer> numList = Arrays.asList(10, 45, 20, 90, 35, 45, 90);

		int max = numList.stream().distinct().max(Comparator.comparingInt(n -> n)).orElse(0);

		System.out.println(max);

		int min = numList.stream().min(Comparator.comparingInt(n -> n)).orElse(0);

		System.out.println(min);

	}

}

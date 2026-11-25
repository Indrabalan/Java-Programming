package com.app.optional;

import java.util.Optional;

public class Exercise1 {

	public static void main(String[] args) {
		// TODO Auto-generated method stub

		String str1 = "Indran";
		String str2 = null;

		System.out.println(Optional.of(str1));
		System.out.println(Optional.ofNullable(str2));

	}

}

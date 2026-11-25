package com.app.methodReferance;

import java.util.function.*;
public class Exercise7 {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		

				
		Function<String,Employee> employeeCreator = Employee::new;
		
		Employee employee = employeeCreator.apply("Indran");
		
		System.out.println(employee.getName());

	}

}

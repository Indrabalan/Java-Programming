package com.app.optional;

import java.util.Optional;

import com.app.methodReferance.Employee;

public class Exercise12 {

	public static void main(String[] args) {
		// TODO Auto-generated method stub

		Employee obj = new Employee("Indran", null);

		Optional<Employee> optionalEmployee = Optional.ofNullable(obj);

		String result = optionalEmployee.map(Employee::getDepartment).orElse("Unknown");

		System.out.println(result);

	}

}

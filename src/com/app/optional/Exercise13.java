package com.app.optional;

import java.util.Optional;

import com.app.methodReferance.Employee;

public class Exercise13 {

	public static void main(String[] args) {
		// TODO Auto-generated method stub

		Employee obj = new Employee("Indran", new Department("IT"));

		Optional<Employee> optionalEmploye = Optional.ofNullable(obj);

		String result = optionalEmploye.map(Employee::getDepartment).map(Department::getDepartment).orElse("Unknown");

		System.out.println(result);

	}

}

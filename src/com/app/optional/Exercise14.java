package com.app.optional;

import java.util.Optional;

import com.app.methodReferance.Employee;

public class Exercise14 {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		
		Employee obj =new Employee("Indran",new Department(null));
		
	    Optional<Employee> optionalEmployee = Optional.ofNullable(obj);
	    
	   String result =  optionalEmployee.flatMap(Employee::getDepartment).map(Department::getDepartment).orElse("Unknown");
	   
	   System.out.println(result);

	}

}

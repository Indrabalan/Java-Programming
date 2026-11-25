package com.app.test2;

import java.util.Arrays;
import java.util.Comparator;
import java.util.DoubleSummaryStatistics;
import java.util.List;
import java.util.Map;
import java.util.Optional;
import java.util.stream.Collector;
import java.util.stream.Collectors;
import java.util.stream.IntStream;
import java.util.stream.Stream;

class Employee {
	private int id;
	private String name;
	private String department;
	private double salary;

	Employee(int id, String name, String department, double salary) {
		this.id = id;
		this.name = name;
		this.department = department;
		this.salary = salary;
	}

	public int getId() {
		return id;
	}

	public String getName() {
		return name;
	}

	public String getDepartment() {
		return department;
	}

	public double getSalary() {
		return salary;
	}

	@Override
	public String toString() {
		return name + " : " + salary;
	}
}

public class secondHighSalary {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		List<Employee> employees = Arrays.asList(new Employee(101, "Indran", "IT", 50000),
				new Employee(101, "Indran", "IT", 40000), new Employee(102, "Ravi", "IT", 30000),
				new Employee(102, "Ravi", "IT", 25000), new Employee(103, "Meena", "HR", 60000),
				new Employee(104, "Karthik", "HR", 20000), new Employee(104, "Karthik", "HR", 15000),
				new Employee(105, "Priya", "Finance", 70000), new Employee(105, "Priya", "Finance", 10000));

		double result1 = employees.stream().map(Employee::getSalary).distinct().sorted(Comparator.reverseOrder())
				.skip(1).findFirst().orElse(0.0);

		System.out.println(result1);

		List<Employee> listResult = employees.stream().filter(n -> n.getSalary() == result1).toList();

		System.out.println(listResult);

		// Find the highest salary in each department.

		Map<String, Optional<Employee>> result2 = employees.stream().collect(Collectors
				.groupingBy(Employee::getDepartment, Collectors.maxBy(Comparator.comparing(Employee::getSalary))));

		System.out.println("High Salary : " + result2);

		employees.stream().collect(Collectors.groupingBy(Employee::getDepartment,
				Collectors.maxBy(Comparator.comparing(Employee::getSalary)))).entrySet().stream().forEach(n -> {
					System.out.println(n.getKey() + ":" + n.getValue().get().getSalary());
				});

		// Find duplicate elements in a list.
		System.out.println("Find duplicate elements in a list.");
		List<Integer> numbers = Arrays.asList(1, 2, 3, 4, 2, 5, 3, 6, 1);

		numbers.stream().collect(Collectors.groupingBy(n -> n, Collectors.counting())).entrySet().stream()
				.filter(n -> n.getValue() > 1).map(Map.Entry::getKey).forEach(System.out::println);

		numbers.stream().collect(Collectors.groupingBy(n -> n, Collectors.counting())).entrySet().stream()
				.filter(n -> n.getValue() > 1).forEach(n -> System.out.println(n.getKey() + " : " + n.getValue()));

		// 4. Find the first non-repeated character in a string.

		System.out.println("4. Find the first non-repeated character in a string.");

		// String name = "Indran";
		String str = "swiss";

		Character reulrc = str.chars().mapToObj(c -> (char) c)
				.collect(Collectors.groupingBy(n -> n, Collectors.counting())).entrySet().stream()
				.filter(n -> n.getValue() == 1).map(Map.Entry::getKey).findFirst().orElse(null);

		System.out.println(reulrc);

		str.chars().mapToObj(c -> (char) c).collect(Collectors.groupingBy(n -> n, Collectors.counting())).entrySet()
				.stream().filter(n -> n.getValue() == 1).map(Map.Entry::getKey).findFirst()
				.ifPresent(System.out::println);

		// 5. Find the frequency of each character in a string.

		String str1 = "programming";

		str1.chars().mapToObj(c -> (char) c).collect(Collectors.groupingBy(n -> n, Collectors.counting())).entrySet()
				.stream().filter(n -> n.getValue() > 1).forEach(n -> {
					System.out.println(n.getKey() + " : " + n.getValue());
				});

		str1.chars().mapToObj(c -> (char) c).collect(Collectors.groupingBy(n -> n, Collectors.counting())).entrySet()
				.stream().forEach(n -> {
					System.out.println(n.getKey() + " : " + n.getValue());
				});

		// 6. Find the frequency of each word in a sentence.

		String str2 = "java spring java microservices spring java";

		Arrays.stream(str2.split("\\s")).collect(Collectors.groupingBy(n -> n, Collectors.counting())).entrySet()
				.stream().forEach(n -> {
					System.out.println(n.getKey() + ":" + n.getValue());
				});

		// 7. Find the first repeated character in a string.

		str.chars().mapToObj(c -> (char) c).collect(Collectors.groupingBy(n -> n, Collectors.counting())).entrySet()
				.stream().filter(n -> n.getValue() > 1).map(Map.Entry::getKey).forEach(n -> {
					System.out.println(n);
				});

		// 8. Find employees whose salary is greater than the average salary.

		employees.stream()
				.filter(n -> n.getSalary() > employees.stream().mapToDouble(Employee::getSalary).average().orElse(0.0))
				.forEach(n -> {
					System.out.println(n);
				});

		double avg = employees.stream().mapToDouble(Employee::getSalary).average().orElse(0.0);

		System.out.println(avg);

		employees.stream().filter(n -> n.getSalary() > avg).sorted(Comparator.comparing(Employee::getSalary))
				.forEach(n -> {
					System.out.println(n);
				});

//		/9. Group employees by department.

		Map<String, List<String>> byDepartment = employees.stream().collect(Collectors
				.groupingBy(Employee::getDepartment, Collectors.mapping(Employee::getName, Collectors.toList())));

		System.out.println(byDepartment);
		// 10. Sort employees by salary using Streams.

		List<Employee> accending = employees.stream().sorted(Comparator.comparingDouble(Employee::getSalary))
				.collect(Collectors.toList());

		System.out.println("Accending order : " + accending);

		List<Employee> descending = employees.stream().sorted(Comparator.comparing(Employee::getSalary).reversed())
				.collect(Collectors.toList());

		System.out.println(descending);

		// 11. Find the maximum/minimum element from a list.

		List<Integer> numbers1 = Arrays.asList(10, 45, 3, 99, 27, 8);

		int min = numbers1.stream().min(Integer::compareTo).orElse(0);

		int max = numbers1.stream().max(Integer::compareTo).orElse(0);

		System.out.println("Min :" + min + " , " + "Max :" + max);

		// 12. Find the top 3 highest salaries.

		List<Double> top3HighSalary = employees.stream().map(Employee::getSalary).distinct().limit(3).toList();

		System.out.println(top3HighSalary);

		List<Employee> top3Name = employees.stream().sorted(Comparator.comparing(Employee::getSalary).reversed())
				.limit(3).toList();

		System.out.println(top3Name);

		// 13. Find the Nth highest salary.

		employees.stream().sorted(Comparator.comparing(Employee::getSalary).reversed()).skip(2).findFirst()
				.ifPresent(System.out::println);

		// 14. Partition numbers into even and odd.

		List<Integer> numbers2 = Arrays.asList(1, 2, 3, 4, 5, 6, 7, 8, 9, 10);

		Map<Boolean, List<Integer>> result12 = numbers2.stream().collect(Collectors.partitioningBy(n -> n % 2 == 0));

		System.out.println("Even : " + result12.get(true));

		System.out.println("Odd : " + result12.get(false));

		// Find the sum/average of salaries.

		double sumSalary = employees.stream().mapToDouble(Employee::getSalary).sum();

		System.out.println(sumSalary);

		double avgSalary = employees.stream().mapToDouble(Employee::getSalary).average().orElse(0.0);

		System.out.println(avgSalary);

//		/16. Convert List<Employee> into Map<Id, Employee>.

		Map<Integer, Employee> map = employees.stream().collect(Collectors.toMap(Employee::getId, e -> e));

		System.out.println(map);

		// 17. Find employees whose names start with a particular character.

		char ch = 'I';

		List<Employee> result = employees.stream().filter(n -> n.getName().startsWith(String.valueOf(ch))).toList();

		System.out.println(result);

//18. Find the longest string in a list.		
		List<String> names = Arrays.asList("java", "spring", "kafka", "microservices", "sql");

		String longestName = names.stream().max(Comparator.comparing(String::length)).orElse("");

		System.out.println(longestName);

		// sum all users and find high salary 3 users

//		employees.stream().collect(Collectors.groupingBy(Employee::getId,Collectors.summarizingDouble(Employee::getSalary)))
//		.entrySet().stream().sorted(Map.Entry.comparingByValue(Comparator.comparingDouble(DoubleSummaryStatistics::getSum).reversed())).limit(3).forEach(n->System.out.println(n.getKey()+":"+n.getValue()));
//		
//		
		employees.stream()
				.collect(Collectors.groupingBy(Employee::getId, Collectors.summarizingDouble(Employee::getSalary)))
				.entrySet().stream()
				.sorted(Map.Entry
						.comparingByValue(Comparator.comparingDouble(DoubleSummaryStatistics::getSum).reversed()))
				.limit(3).forEach(n -> System.out.println(n.getKey() + " : " + n.getValue()));

		// Reverse String

		String str11 = "Indran";

		String reverse = IntStream.range(0, str11.length()).mapToObj(n -> str11.charAt(str11.length() - 1 - n))
				.map(String::valueOf).collect(Collectors.joining());
		
		System.out.println(reverse);

	}

}

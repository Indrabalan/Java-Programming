package com.app.test;

import java.util.*;
import java.util.stream.*;

class Order {
	private Long id;
	private Double amount;

	// Constructor
	public Order(Long id, Double amount) {
		this.id = id;
		this.amount = amount;
	}

	// Getters
	public Long getId() {
		return id;
	}

	public Double getAmount() {
		return amount;
	}

	// ToString method for easy printing
	@Override
	public String toString() {
		return "Order{" + "id=" + id + ", amount=" + amount + '}';
	}
}

public class AmountFIndHigest {
	public static void main(String[] args) {
		List<Order> orders = Arrays.asList(new Order(101L, 5000.0), new Order(102L, 7000.0), new Order(101L, 10000.0),
				new Order(103L, 6000.0), new Order(102L, 11000.0), new Order(104L, 3000.0), new Order(105L, 22000.0),
				new Order(101L, 10000.0));

		orders.stream().collect(Collectors.groupingBy(Order::getId, Collectors.summingDouble(Order::getAmount)))
				.entrySet().stream().sorted((a, b) -> Double.compare(b.getValue(), a.getValue())).limit(1)
				.forEach(n -> System.out.println(n.getKey() + " = " + n.getValue()));

		orders.stream().collect(Collectors.groupingBy(Order::getId, Collectors.summingDouble(Order::getAmount)))
				.entrySet().stream().min(Map.Entry.comparingByValue()).ifPresent(n -> {
					System.out.println(n.getKey() + " = " + n.getValue());
				});
		// Find the total amount grouped by customer ID.

		double totalResult = orders.stream()
				.collect(Collectors.groupingBy(Order::getId, Collectors.summingDouble(Order::getAmount))).values()
				.stream().mapToDouble(Double::doubleValue).sum();

		System.out.println(totalResult);

		// Find the highest total amount by customer ID
		orders.stream().collect(Collectors.groupingBy(Order::getId, Collectors.summingDouble(Order::getAmount)))
				.entrySet().stream().max(Map.Entry.comparingByValue()).ifPresent(n -> {
					System.out.println(n.getKey() + " = " + n.getValue());
				});
		orders.stream().collect(Collectors.groupingBy(Order::getId, Collectors.summingDouble(Order::getAmount)))
				.entrySet().stream().max(Map.Entry.comparingByValue())
				.ifPresent(e -> System.out.println("Customer " + e.getKey() + " = " + e.getValue()));

		// Find the lowest total amount by customer ID.

		orders.stream().collect(Collectors.groupingBy(Order::getId, Collectors.summingDouble(Order::getAmount)))
				.entrySet().stream().min(Map.Entry.comparingByValue()).ifPresent(n -> {
					System.out.println(n.getKey() + " - " + n.getValue());
				});

		// Count the number of orders for each customer ID

		orders.stream().collect(Collectors.groupingBy(Order::getId, Collectors.counting())).entrySet().stream()
				.forEach(n -> {
					System.out.println(n.getKey() + " = " + n.getValue());
				});

		// Find the highest order amount

		orders.stream().mapToDouble(Order::getAmount).max().ifPresent(n -> {
			System.out.println(n);
		});

		// Find the total amount of all orders

		double totalAmount = orders.stream().mapToDouble(Order::getAmount).sum();

		System.out.println(totalAmount);

		// Find the second-highest order amount

		orders.stream().collect(Collectors.groupingBy(Order::getId, Collectors.summingDouble(Order::getAmount)))
				.entrySet().stream().sorted((a, b) -> Double.compare(b.getValue(), a.getValue())).limit(3)
				.forEach(n -> {
					System.out.println(n.getKey() + " = " + n.getValue());
				});

		orders.stream().map(Order::getAmount).distinct().sorted(Comparator.reverseOrder()).skip(1).findFirst()
				.ifPresent(n -> {
					System.out.println(n);
				});

		// Find customer IDs with more than 2 orders

		orders.stream().collect(Collectors.groupingBy(Order::getId, Collectors.summingDouble(Order::getAmount)))
				.entrySet().stream().filter(n -> n.getValue() > 2).map(Map.Entry::getKey).forEach(System.out::println);

	}
}
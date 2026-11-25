package com.app.test2;

import java.util.Arrays;
import java.util.stream.Collectors;
import java.util.stream.IntStream;

public class ReverseString {

	public static void main(String[] args) {
		String text = "Indrabalan";

		String reverse = IntStream.range(0, text.length()).mapToObj(n -> text.charAt(text.length() - 1 - n))
				.map(String::valueOf).collect(Collectors.joining());

		System.out.println(reverse);

		char[] text1 = { 'H', 'e', 'l', 'l', 'o' };

		String reverse1 = IntStream.range(0, text1.length).mapToObj(n -> text1[text1.length - 1 - n])
				.map(String::valueOf).collect(Collectors.joining());

		System.out.println(reverse1);

		char[] reverse2 = IntStream.range(0, text1.length).mapToObj(n -> text1[text1.length - 1 - n])
				.map(String::valueOf).collect(Collectors.joining()).toCharArray();

		System.out.println(reverse1);
		System.out.println(text1);

		String str11 = "Indran";

		String reverse11 = IntStream.range(0, str11.length()).mapToObj(n -> str11.charAt(str11.length() - 1 - n))
				.map(String::valueOf).collect(Collectors.joining());

		System.out.println(reverse11);

		char arr[] = { 'h', 'e', 'l', 'l', 'o' };

		String reverse12 = IntStream.range(0, arr.length).mapToObj(n -> arr[arr.length - 1 - n]).map(String::valueOf)
				.collect(Collectors.joining());

		System.out.println(reverse12);

		char[] reverse13 = IntStream.range(0, arr.length).mapToObj(n -> arr[arr.length - 1 - n]).map(String::valueOf)
				.collect(Collectors.joining()).toCharArray();

		System.out.println(reverse13);
		
		Qualities We Value

		Experience with Apache Spark, Hadoop and Big Data platforms.

		Knowledge of enterprise system integration and AIOps.

		Hands-on experience implementing multi-cloud infrastructure automation using Terraform

		AI & GenAI: OpenAI, Claude, RAG, Prompt Engineering, Vector DB, Embeddings, MCP, n8n

		Programming: C#, Python, JavaScript, Node.js, Express.js, ASP.NET MVC, React

		Databases: SQL Server, PostgreSQL, MongoDB, Hive, HBase

		Cloud: AWS, Azure, Google, Huawei, Docker, Linux, Windows

		Integration: REST APIs, ServiceNow, RabbitMQ, WebSphere MQ, Postman, Jira

	}

}

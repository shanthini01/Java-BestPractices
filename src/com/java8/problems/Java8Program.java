/**
 * 
 */
package com.java8.problems;

import java.text.ParseException;
import java.text.SimpleDateFormat;
import java.time.LocalDate;
import java.time.LocalDateTime;
import java.time.LocalTime;
import java.time.ZonedDateTime;
import java.time.format.DateTimeFormatter;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.Date;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Map.Entry;
import java.util.Optional;
import java.util.Scanner;
import java.util.Set;
import java.util.function.Function;
import java.util.stream.Collectors;
import java.util.stream.Stream;

/**
 * 
 */
public class Java8Program {
	public static void main(String[] args) throws ParseException {
		// program1();
		// program2();
		// program3();
		// program4();
		// program5();
		// program6();
		// program7();
		// program8();
		// program9();
		// program10();
		// program11();
		// program12();
		// program13();
		// program14();
		// program15();
		// program16();
	}


	/**
	 * 
	 */
	private static void program16() {
		/*
		 * How to find the maximum value in a list of integers using Stream & Method
		 * Refrerence?
		 */
		List<Integer> numList = Arrays.asList(1, 4, 34, 23, 15, 18, 135, 0, 1, 2, 7);
		Integer max = numList.stream().max((a, b) -> a.compareTo(b)).get();
		System.out.println(max);
		List<Integer> numList1 = new ArrayList<Integer>();
		Optional<Integer> maxa = numList1.stream().max(Integer::compare);
		System.out.println(maxa.orElse(-1));
	}


	/**
	 * 
	 */
	private static void program15() {
		/*
		 * How to sort a list of strings by length using Lambda expressions?
		 */
		List<String> colors = Arrays.asList("Red", "Black", "green", "Blue");
		// not change the list order
		colors.stream().sorted((a, b) -> Integer.compare(a.length(), b.length())).forEach(System.out::println);
		System.out.println(colors);
		// change order of list
		Collections.sort(colors, (a, b) -> Integer.compare(a.length(), b.length()));
		System.out.println(colors);
	}


	/**
	 * 
	 */
	private static void program14() {
		/*
		 * How to filter and collect a list of strings that start with a specific letter
		 * using Java 8 Stream?
		 */
		List<String> colors = Arrays.asList("Red", "Black", "green", "Blue");
		String letter = "g";
		List<String> result = colors.stream().filter(c -> c.startsWith(String.valueOf(letter)))
				.collect(Collectors.toList());
		System.out.println(result);
		List<String> result1 = colors.stream()
				.filter(c -> c.toLowerCase().startsWith(String.valueOf("b").toLowerCase()))
				.collect(Collectors.toList());
		System.out.println(result1);
	}


	/**
	 * 
	 */
	private static void program13() {
		/*
		 * Write a Java program using Stream to create a map from a list of strings
		 * where the key is the string and the value is its length?
		 */
		List<String> colors = Arrays.asList("Red", "Black", "green", "Blue");
		Map<String, Integer> a = colors.stream().collect(Collectors.toMap(c -> c, c -> c.length()));
		colors.stream().collect(Collectors.toMap(c -> c, String::length));
		System.out.println(a);
	}


	/**
	 * 
	 */
	private static void program12() {
		/*
		 * How to create various collections using Factory Method of Java 9 ?
		 */
		// unmodifiable collections
		List<Integer> lisfact = List.of(2, 3, 5, 6, 7);
		// lisfact.removeLast(); // throw java.lang.UnsupportedOperationException
		// System.out.println(lisfact.stream().filter(i -> i !=
		// 7).collect(Collectors.toList()));
		System.out.println(lisfact);
		Set<String> setsfactory = Set.of("po", "tiger", "master");
		System.out.println(setsfactory);
		Map<Integer, Integer> mapfactory = Map.of(1, 29, 2, 30, 3, 40);
		System.out.println(mapfactory);

		List<Integer> lisfactG = List.<Integer>of(2, 3, 5, 6, 7);
		System.out.println(lisfactG);
		Set<String> setsfactoryG = Set.<String>of("po", "tiger", "master");
		System.out.println(setsfactoryG);
		Map<Integer, Integer> mapfactoryG = Map.<Integer, Integer>of(1, 29, 2, 30, 3, 40);
		System.out.println(mapfactoryG);
	}


	/**
	 * 
	 */
	private static void program11() {
		/*
		 * How to iterate and modify values in a Map using Java 8?
		 */
		Map<String, String> map = new HashMap<String, String>();
		map.put("Effective Java", "Kathy Sierra");
		map.put("Spring in Action", "Craig Walls");
		map.put("Hibernate in Action", "Gavin King");
		//map.put("Pro Angular", "Freeman");
		map.put("Pro Spring Boot", "Felipe Gutierrez");
		// map.entrySet().add("Pro Angular","Freeman");
		System.out.println("-----------------");
		map.entrySet().forEach(System.out::println);
		map.compute("java", (k, v) -> "Bala");
		System.out.println("-----------------");
		map.entrySet().forEach(System.out::println);
		map.computeIfAbsent("java", (v) -> "swamy");
		map.computeIfAbsent("java1", (v) -> "swamy");
		System.out.println("-----------------");
		map.entrySet().forEach(System.out::println);
		map.computeIfPresent("java", (k, v) -> "Balaguruswamy");
		System.out.println("-----------------");
		map.entrySet().forEach(System.out::println);
	}


	/**
	 * 
	 */
	private static void program10() {
		/*
		 * How many ways are there to print key and values of map.
		 * How to print keys & values of a Map using Java 8 ?
		 */
		Map<Integer, String> numMap = Map.of(1, "one", 2, "two", 3, "three");
		numMap.forEach((a, b) -> System.out.println(a + "-" + b));
		numMap.entrySet().forEach(System.out::println);
		numMap.keySet().forEach(System.out::println);
		numMap.values().forEach(System.out::println);
		System.out.println("---------\n");
		// using iterator
		Iterator<Entry<Integer, String>> i = numMap.entrySet().iterator();
		while (i.hasNext()) {
			System.out.println(i.next());
		}
		Iterator<Integer> keys = numMap.keySet().iterator();
		while (keys.hasNext()) {
			System.out.println(keys.next());
		}
		Iterator<String> values = numMap.values().iterator();
		while (values.hasNext()) {
			System.out.println(values.next());
		}
		System.out.println("---------\n");
		// Enhanced for loop
		for (Integer k : numMap.keySet()) {
			System.out.println(k);
		}
		for (String v : numMap.values()) {
			System.out.println(v);
		}
		for (Entry<Integer, String> it : numMap.entrySet()) {
			System.out.println(it);
		}
		System.out.println("---------\n");
		// Using Java 8 – Collection.stream() and Stream.forEach()
		numMap.entrySet().stream().forEach(System.out::println);
		numMap.keySet().stream().forEach(System.out::println);
		numMap.values().stream().forEach(System.out::println);
		System.out.println("---------\n");
		// Using Java 8 – Collection.iterator() and Iterator.forEachRemaining()
		numMap.entrySet().stream().iterator().forEachRemaining(System.out::println);
		numMap.keySet().stream().iterator().forEachRemaining(System.out::println);
		numMap.values().stream().iterator().forEachRemaining(System.out::println);
		System.out.println("---------\n");
		// Using Java 8 – Stream.of() + Collection.toArray() + Stream.forEach()
		Stream.of(numMap.entrySet().toArray()).forEach(System.out::println);
		Stream.of(numMap.values().toArray()).forEach(System.out::println);
		Stream.of(numMap.keySet().toArray()).forEach(System.out::println);
		// Using Java 8 - Stream.of() and Collection.toString() and Stream.forEach()
		Stream.of(numMap.entrySet().toString()).forEach(System.out::println);
		Stream.of(numMap.values().toString()).forEach(System.out::println);
		Stream.of(numMap.keySet().toString()).forEach(System.out::println);
	}


	/**
	 * 
	 */
	private static void program9() {
		/*
		 * How many ways are there to initialize a set.
		 */
		// Traditional way
		Set<Integer> setNum = new HashSet<Integer>();
		setNum.add(1);
		setNum.add(2);
		System.out.println(setNum);
		// Anonymous inner class
		Set<Integer> setNum1 = new HashSet<>() {
			{
				add(1);
				add(123);

			}
		};
		System.out.println(setNum1);
		// of method
		Set<String> colorset = Set.of("Red", "blue", "green", "white");
		System.out.println(colorset);
		// using stream()
		Set<Double> setDouble = Stream.of(2.3, 3.77, 2.1).collect(Collectors.toSet());
		System.out.println(setDouble);
		Set<Double> setDouble1 = Stream.of(2.3, 3.77, 2.1, 70.0).collect(Collectors.toCollection(HashSet::new));
		System.out.println(setDouble1);
		// using existing collection
		Set<Character> charSet = new HashSet<>(Arrays.asList('a', 'd', 'e'));
		System.out.println(charSet);
	}

	/**
	 * 
	 */
	private static void program8() {
		/*
		 * How to retrieve values from set in java 8.
		 */
		Set<String> setString = Set.of("one", "two", "three");
		setString.stream().sorted((o1, o2) -> o2.compareTo(o1)).forEach(System.out::println);
	}

	/**
	 * 
	 */
	private static void program7() {
		/*
		 * How to iterate a map containing a list of string in a java 8.
		 */
		Map<String, List<String>> mp1 = new HashMap<>();
		mp1.put("cities", List.of("mdu", "mds", "cmt"));
		mp1.put("colors", List.of("red", "blue", "green"));
		mp1.forEach((a, b) -> System.out.println(a + " - " + b));
		mp1.entrySet().stream().filter(a -> a.getKey() == "colors").forEach(e -> System.out.println(e));
	}

	/**
	 * 
	 */
	private static void program6() {
		/*
		 * How to count occurence of each character of string in java 8.
		 */
		String words = "Hello java";
		Map<Character, Long> a = words.chars().mapToObj(c -> (char) c)
				.collect(Collectors.groupingBy(Function.identity(), Collectors.counting()));
		
		System.out.println(a);
	}

	/**
	 * 
	 */
	private static void program5() {
		/*
		 * How to find next/previous(tomorrow/yesterday) date in java.
		 */
		LocalDate date = LocalDate.now();
		System.out.println("today date : " + date);
		System.out.println("next or tomorrow Date : " + date.plusDays(1));
		System.out.println("previous or yesterday Date : " + date.minusDays(1));
	}

	/**
	 * @throws ParseException
	 */
	private static void program4() throws ParseException {
		/*
		 * How to convert String to Date Object in Java 8
		 * 
		 */
		// java.util.LocalDate
		LocalDate localdate = LocalDate.parse("2023-08-12"); // yyyy-mm-dd
		System.out.println(localdate);
		// java.util.LocalDateTime
		LocalDateTime localDateTime = LocalDateTime.parse("2025-08-20T18:40:40");
		System.out.println(localDateTime);
		// java.util.LocalTime
		LocalTime localtime = LocalTime.parse("18:49:30");
		System.out.println(localtime);
		
		// java.util.date
		SimpleDateFormat simDateFormat = new SimpleDateFormat("dd-mm-yyyy");
		Date simDate = simDateFormat.parse("24-09-2023");
		System.out.println(simDate);

		// java.time.zonedDateTime
		DateTimeFormatter format = DateTimeFormatter.ofPattern("dd/mm/yyyy");
		ZonedDateTime zonedate = ZonedDateTime.parse("09/09/2020", format);
		System.out.println(zonedate);
	}

	/**
	 * 
	 */
	private static void program3() {
		/*
		 * How to remove all duplicates from an array of integers in java using Java 8
		 * 
		 */
		Integer[] intArray = { 2, 2, 3, 4, 5, 5, 8, 8, 5, 6, 6, 7, 2, 1, 0, 9, 2, 9, 7, 0 };
		Integer[] distinct = Stream.of(intArray).distinct().toArray(Integer[]::new);
		System.out.println(Arrays.toString(distinct));
	}

	/**
	 * 
	 */
	private static void program2() {
		/*
		 * How to filter an array of strings by a given prefix using Java 8 Stream
		 */

		List<String> wordlist = List.of("Many", "Mango", "Java","word", "cat", "dog", "cow", "javascript");
		String prefix = "j";
		/*
		 * case insensitive 
		 * String[] stringArray = wordlist.stream().filter(n ->
		 * n.toUpperCase().startsWith(prefix.toUpperCase())) .toArray(String[]::new);
		 */
		// case sensitive
		String[] stringArray = wordlist.stream().filter(n -> n.startsWith(prefix))
				.toArray(String[]::new);
		System.out.println(Arrays.toString(stringArray));
	}

	/**
	 * 
	 */
	private static void program1() {
		/*
		 * How to count the number of occurrences of a given word in a list of strings
		 * using Java 8
		 * 
		 */
		List<String> wordlist = List.of("Many morning", "Many", "word", "cat", "dog", "cat", "many", "word", "cat",
				"Many", "word", "cat", "dog", "cat legs", "many", "dog", "cat food", "many", "is", "a", "we", "call");
		wordlist.stream().distinct().forEach(System.out::println);
		System.out.println("Enter a word to get count :");
		Scanner sc = new Scanner(System.in);
		String word = sc.next();
		long count = wordlist.stream().filter(n -> n.equals(word)).count();
		// solution :
		System.out.println("word count : " + count);
		System.out.println(wordlist.stream()
				.flatMap(s -> Arrays.stream(s.split(" ")))
				.filter(n->n.equals("cat"))
				.count());
		sc.close();
	}
}

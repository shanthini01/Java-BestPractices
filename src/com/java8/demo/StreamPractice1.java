/**
 * 
 */
package com.java8.demo;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.Arrays;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.stream.DoubleStream;
import java.util.stream.IntStream;
import java.util.stream.LongStream;
import java.util.stream.Stream;

/**
 * 
 */
public class StreamPractice1 {
	/**
	 * @param args
	 * @throws IOException
	 */
	public static void main(String[] args) throws IOException {
	/**
	 * STRAEM CREATION 
	 * sequential stream - stream() 
	 * ParallelStream - stream()
	 */
	// 1. Empty stream Steam.empty()
	System.out.println("1. Empty stream : ");
	Stream<Integer> numStream = Stream.empty();
	System.out.println(numStream);

	// 2. Stream.of() values and T
	System.out.println("2. Stream.of(values) : ");
	numStream = Stream.of(1, 2, 3, 4, 5, 6);
	numStream.forEach(num -> System.out.print(num + " "));
	System.out.println();
	String word = "Hello streams";
	Stream<String> streamstr = Stream.of(word);
	System.out.println(streamstr.toList());

	// 3. Using Arrays = Arrays.stream(array_variable)
	System.out.println("3. using Array : ");
	Integer[] arr = { 11, 23, 45, 67, 89, 36, 43 };
	System.out.println(Arrays.stream(arr).toList());
	String[] strArr = new String[3];
	strArr[0] = "apple";
	strArr[1] = "Mango";
	strArr[2] = "grape";
	System.out.println(Arrays.stream(strArr).toList());

	// 4. Using Collection list, set, map(entryset) - using stream method
	System.out.println("4. Using Collection list, set, map ");
	List<String> list1 = List.of("one", "two", "three", "four");
	System.out.println("list stream: " + list1.stream().toList());
	Set<Double> doubleSet = Set.of(2.34, 3.21, 34.4657, 4.23456);
	Stream<Double> doubleSetStream = doubleSet.stream();
	System.out.println("set stream: " + doubleSetStream.toList());
	Map<String, Integer> map1 = Map.of("id", 001, "salary", 2000, "age", 36);
	System.out.println("map stream: " + map1.entrySet().stream().toList());
	
	// 5. primitive stream
	IntStream intstreamdemo = IntStream.of(6, 5, 8, 90, 964, 242);
	System.out.println("IntStream: ");
	intstreamdemo.forEach(System.out::println);
	DoubleStream doublestreamdemo = DoubleStream.of(6.34, 5, 8.9876, 90.0987670, 9.00064, 24.000);
	System.out.println("DoubleStream: ");
	doublestreamdemo.forEach(System.out::println);
	LongStream longStreamdemo = LongStream.of(34567, 267890, 987654, 2345, 987, 98765431);
	System.out.println("LongStream: ");
	longStreamdemo.forEach(System.out::println);

	// 6. from Files(IO)

	try (Stream<String> lines = Files.lines(Path.of("resource files/sample.txt"))) {
		lines.forEach(System.out::println);
	}
	
	// 7. Stream.generate()

	Stream<Double> doubleGenerateStream = Stream.generate(Math::random).limit(5);
	System.out.println("stream generator : " + doubleGenerateStream.toList());

	// 8. stream.iterate()

	Stream<Integer> integerIterateStream = Stream.iterate(8, n -> n - 2).limit(6);
	System.out.println("stream iterate : " + integerIterateStream.toList());
	List<Integer> li = Stream.iterate(2, n -> n + 1).limit(30).toList();
	System.out.println(li);
	System.out.println(li.parallelStream().filter(n -> n % 3 == 0).reduce((s1, s2) -> s1 + s2));

}
}

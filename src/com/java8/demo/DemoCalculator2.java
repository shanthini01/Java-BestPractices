/**
 * 
 */
package com.java8.demo;

/**
 * 
 */
public class DemoCalculator2 implements MyCalculatorDemo, MycalculatorDemoI {

	@Override
	public int calc(int a, int b) {
		return a + b;
	}

	@Override
	public void start() {// diamond promblem
		// Multiple Interface Inheritance Rules
		// What happens when a class implements multiple interface having the same
		// default method signature
		// it cause ambiguity problem
		// three ways to resolve this issue
		// 1. explicitily provide implementation for the method
		System.out.println("child class start implementation");

		// 2. implement any one from the parent
		MycalculatorDemoI.super.start();

		// implement both default method
		MyCalculatorDemo.super.start();
		MycalculatorDemoI.super.start();
	}

	@Override
	public int calc(int a, int b, int c) {
		return a + b + c;
	}

	public static void main(String[] args) {
		DemoCalculator2 demo = new DemoCalculator2();
		System.out.println(demo.calc(3, 4));
		demo.start();
		System.out.println(demo.calc(4, 5, 6));
		MyCalculatorDemo.sblock();

	}

}

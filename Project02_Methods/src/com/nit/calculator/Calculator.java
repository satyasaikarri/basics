package com.nit.calculator;

public class Calculator {

	public int add(int a, int b) {
		int c = a + b;
		return c;
	}

	public int sub(int a, int b) {
		return a - b;
	}

	public int mul(int a, int b) {
		return a * b;
	}

	public int div(int a, int b) {
		return a / b;
	}

	public static void main(String[] args) {

		Calculator cal1 = new Calculator();
		System.out.println(cal1.add(5, 6));
		System.out.println(cal1.sub(5, 6));
		System.out.println(cal1.mul(5, 6));
		System.out.println(cal1.div(5, 6));

	}

}

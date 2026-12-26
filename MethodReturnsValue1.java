package com.MethodThatReturnsValue;

public class MethodReturnsValue1 {

	public String m1() {
		String s = "Java";
		String s1 = "Programming";
		return s + s1;
	}

	public static void main(String[] args) {
		MethodReturnsValue1 val = new MethodReturnsValue1();

		// val.m1();

		System.out.println(val.m1());

	}

}

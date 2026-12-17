package com.Parameterised;

public class parameter {
	
	public void m1(int a, int b) {
		
		System.out.println(a+b);
		
	}
	
	public void m2(int j,int k) {
		System.out.println(j*k);
	}

	public static void main(String[] args) {
		
		parameter p=new parameter();
		p.m1(10, 356);
		p.m2(5, 5);
	}
}

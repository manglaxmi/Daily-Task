package com.Contructor;

public class Test {
	
	Test(int l){
		System.out.println("this is constructor calling..........");
		
	}
	
	Test(String str){
		System.out.println("String contructore calling.........");
	}
public static void main(String[] args) {
	Test t=new Test(265);
	
	Test te=new Test("Laxmi");
	
	
}
}

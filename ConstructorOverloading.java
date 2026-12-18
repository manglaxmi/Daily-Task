package com.Constructoroverloading;

public class ConstructorOverloading {
	
	ConstructorOverloading(int x){
		System.out.println("Int method");
	}
	
ConstructorOverloading(int a, String s){
		System.out.println("int and String method");
		ConstructorOverloading c=new ConstructorOverloading("Gemini", 'A',63.50);
		
	}

ConstructorOverloading(String s1, char c, double d){
	
	System.out.println("String ,char and double");
	ConstructorOverloading oo=new ConstructorOverloading(56);
	
}


	public static void main(String[] args) {
	

		ConstructorOverloading co=new ConstructorOverloading(10,"Laxmi");
		
		ConstructorOverloading co1=new ConstructorOverloading("Java", 'B', 68.68);

	
}
}
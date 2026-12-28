package com.Encapsulation;

class Encapsulation {

	
	private int id;
	private String name;
	private int age;

	public void setId(int id) {
		this.id = id;
	}

	public void setName(String name) {
		this.name = name;
	}

	public void setAge(int age) {

		this.age = age;

	}

	public int getId() {
		return id;
	}

	public String getName() {
		return name;
	}

	public int getAge() {
		return age;
	}

	public static void main(String[] args) {

		Encapsulation s = new Encapsulation();

		
		s.setId(101);
		s.setName("Laxmi");
		s.setAge(26);

		
		System.out.println("ID: " + s.getId());
		System.out.println("Name: " + s.getName());
		System.out.println("Age: " + s.getAge());
	}
}

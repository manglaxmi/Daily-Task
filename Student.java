package com.StudentWithMultipleConstructor;

public class Student {

  
    Student() {
        System.out.println("Default Constructor");
    }

   
    Student(String name) {
        System.out.println("Student Name: " + name);
    }
    
    Student(String s, String s2, int a){
    	System.out.println("Two Strings and one integer Value constructor");
    	
    	System.out.println("String1 :" +s);
    	System.out.println("String2 :" +s2);
    	System.out.println("integer value :" +a);
    	
    }

    
   Student(String clgname, char grade) {
        System.out.println("Collage Name: " + clgname);
        System.out.println("Student Grade: " + grade);
    }

    
    Student(String cource, int age, double marks) {
        System.out.println("cource Name: " + cource);
        System.out.println("Student Age: " + age);
        System.out.println("Student Marks: " + marks);
    }

    public static void main(String[] args) {

        Student s1 = new Student();

        Student s2 = new Student("Laxmi");

        Student s3 = new Student("Konika ", 'B');

        Student s4 = new Student("Java", 26, 68.5);
        
        Student s5=new Student("Laxmi", "Mang", 65652);
    }
}
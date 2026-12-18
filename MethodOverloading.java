package com.Methodoverloadnig;

public class MethodOverloading {

    public void m1(int a) {
        System.out.println("M1 method");
    }

    public void m2() {
        System.out.println("M2 method");

        this.m3("Java", 65.845f);
    }

    public void m3(String s, float g) {
        System.out.println("M3 method");

        this.m4('j', 68.99);
    }

    public void m4(char c, double d) {
        System.out.println("M4 method");

        this.m5("Python");
    }

    public void m5(String t) {
        System.out.println("M5 method");

        this.m1(65);
    }

    public static void main(String[] args) {

        MethodOverloading m = new MethodOverloading();

        m.m2();
    }
}
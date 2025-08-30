package com.algocoding;

public class Runner {
    public static void main(String[] args) {
        A a = new AImpl(1, "Joe");

        a.print("This is a test");

        a.customPrint();

        A.print();
    }
}

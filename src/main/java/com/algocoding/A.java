package com.algocoding;

public interface A {

    default void print(String s) {
        System.out.println(s);
    }

    static void print() {
        System.out.println("Hello World");
    }

    void customPrint();
}

package com.algocoding;

public class AImpl implements A {
    private int id;
    private String name;

    public AImpl() {
    }

    public AImpl(int id, String name) {
        this.id = id;
        this.name = name;
    }

    @Override
    public void customPrint() {
        System.out.printf("%s %s\n", id, name);
    }
}

package org.example.src;

import java.util.ArrayList;

public class VarAfterExample {
    public static void main(String[] args) {
        var names = new ArrayList<String>();
        names.add("Chetan");
        names.add("John");

        for (var name : names) {
            System.out.println(name.toUpperCase());
        }
    }
}

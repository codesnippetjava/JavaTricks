package org.example.src;

import java.util.ArrayList;
import java.util.Iterator;

public class VarBeforeExample {
    public static void main(String[] args) {
        ArrayList<String> names = new ArrayList<String>();
        names.add("Chetan");
        names.add("John");

        for (Iterator<String> it = names.iterator(); it.hasNext(); ) {
            String name = it.next();
            System.out.println(name.toUpperCase());
        }
    }
}
package org.example.src;

public class InstanceofAfterExample {
    public static void main(String[] args) {
        Object obj = "Hello World";

        if (obj instanceof String s) {
            System.out.println(s.toUpperCase());
        }
    }
}

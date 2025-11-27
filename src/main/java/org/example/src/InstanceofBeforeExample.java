package org.example.src;

public class InstanceofBeforeExample {
    public static void main(String[] args) {
        Object obj = "Hello World";

        if (obj instanceof String) {
            String s = (String) obj;
            System.out.println(s.toUpperCase());
        }
    }
}

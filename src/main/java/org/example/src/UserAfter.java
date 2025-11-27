package org.example.src;

public record UserAfter(String name, int age) {
    public static final String VERSION = "1.0";

    public int distanceSquared() {
        return 5;
    }
}

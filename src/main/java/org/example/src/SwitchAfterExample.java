package org.example.src;

public class SwitchAfterExample {
    public static void main(String[] args) {
        int day = 3;

        String type = switch (day) {
            case 1, 2, 3 -> "Weekday";
            case 4, 5 -> "Still Weekday";
            default -> "Weekend";
        };

        System.out.println(type);

        Object obj = "Java";

        String result = switch (obj) {
            case String s -> "String length: " + s.length();
            case Integer i -> "Integer value: " + i;
            default -> "Unknown type";
        };

        System.out.println(result);

        int score = 85;

        String grade = switch (score / 10) {
            case 10, 9 -> "A";
            case 8 -> {
                System.out.println("Good performance");
                yield "B";
            }
            case 7 -> "C";
            default -> "D";
        };

        System.out.println(grade);
    }
}

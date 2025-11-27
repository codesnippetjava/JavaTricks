package org.example.src;

public class SwitchBeforeExample {
    public static void main(String[] args) {
        int day = 3;
        String type;

        switch (day) {
            case 1:
            case 2:
            case 3:
                type = "Weekday";
                break;
            case 4:
            case 5:
                type = "Still Weekday";
                break;
            default:
                type = "Weekend";
        }

        System.out.println(type);
    }
}

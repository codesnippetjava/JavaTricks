package org.example.src;

public class RecordAfterExample {
    public static void main(String[] args) {
        var u = new UserAfter("Chetan", 30);
        System.out.println(u);
        u.distanceSquared();
        System.out.println(u.VERSION);
        System.out.println(u.name());
        System.out.println(u.age());
    }
}

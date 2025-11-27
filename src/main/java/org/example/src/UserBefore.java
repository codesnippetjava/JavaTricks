package org.example.src;

public class UserBefore {
    private final String name;
    private final int age;

    public UserBefore(String name, int age) {
        this.name = name;
        this.age = age;
    }

    public String name() {
        return name;
    }

    public int age() {
        return age;
    }

    @Override
    public String toString() {
        return "UserBefore{name='" + name + "', age=" + age + "}";
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (!(o instanceof UserBefore that)) return false;
        return age == that.age && name.equals(that.name);
    }

    @Override
    public int hashCode() {
        return name.hashCode() + age;
    }
}

import java.util.*;

// Practice example: MethodOverriding
// Time: O(1); auxiliary space: O(1)
public class MethodOverriding {
    static class Animal { void speak(){System.out.println("Animal speaks");} }
    static class Dog extends Animal { @Override void speak(){System.out.println("Dog barks");} }
    public static void main(String[] args) {
        // Demonstrate the algorithm with sample data.
        Animal a=new Dog();
        a.speak();
    }
}
// Expected output: Dog barks

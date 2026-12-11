import java.util.*;

// Practice example: MethodOverloading
// Time: O(1); auxiliary space: O(1)
public class MethodOverloading {
    static int add(int a,int b){return a+b;}
    static double add(double a,double b){return a+b;}
    public static void main(String[] args) {
        // Demonstrate the algorithm with sample data.
        System.out.println(add(2,3));
        System.out.println(add(2.5,3.5));
    }
}
// Expected output: 5 / 6.0

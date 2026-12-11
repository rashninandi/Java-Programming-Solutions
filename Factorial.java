import java.util.*;

// Practice example: Factorial
// Time: O(n); auxiliary space: O(n)
public class Factorial {
    static long fact(int n){ return n<=1?1:n*fact(n-1); }
    public static void main(String[] args) {
        // Demonstrate the algorithm with sample data.
        System.out.println(fact(5));
    }
}
// Expected output: 120

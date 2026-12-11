import java.util.*;

// Practice example: Fibonacci
// Time: O(n); auxiliary space: O(1)
public class Fibonacci {
    
    public static void main(String[] args) {
        // Demonstrate the algorithm with sample data.
        int a=0,b=1;
        for(int i=0;i<7;i++){ System.out.print(a+" ");
        int c=a+b;
        a=b;
        b=c;
        }
    }
}
// Expected output: 0 1 1 2 3 5 8

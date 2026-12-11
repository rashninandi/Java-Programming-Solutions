import java.util.*;

// Practice example: SumOfDigits
// Time: O(log n); auxiliary space: O(1)
public class SumOfDigits {
    
    public static void main(String[] args) {
        // Demonstrate the algorithm with sample data.
        int n=1234,sum=0;
        while(n>0){sum+=n%10;n/=10;} System.out.println(sum);
    }
}
// Expected output: 10

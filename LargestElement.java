import java.util.*;

// Practice example: LargestElement
// Time: O(n); auxiliary space: O(1)
public class LargestElement {
    
    public static void main(String[] args) {
        // Demonstrate the algorithm with sample data.
        int[] a={4,9,2};
        int max=a[0];
        for(int x:a) max=Math.max(max,x);
        System.out.println(max);
    }
}
// Expected output: 9

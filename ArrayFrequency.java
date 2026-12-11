import java.util.*;

// Practice example: ArrayFrequency
// Time: O(n) expected; auxiliary space: O(n)
public class ArrayFrequency {
    
    public static void main(String[] args) {
        // Demonstrate the algorithm with sample data.
        int[] a={2,1,2,3};
        Map<Integer,Integer> m=new LinkedHashMap<>();
        for(int x:a) m.put(x,m.getOrDefault(x,0)+1);
        System.out.println(m);
    }
}
// Expected output: {2=2, 1=1, 3=1}

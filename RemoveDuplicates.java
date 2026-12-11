import java.util.*;

// Practice example: RemoveDuplicates
// Time: O(n) expected; auxiliary space: O(n)
public class RemoveDuplicates {
    
    public static void main(String[] args) {
        // Demonstrate the algorithm with sample data.
        int[] a={1,2,1,3};
        HashMap<Integer,Boolean> seen=new HashMap<>();
        for(int x:a) if(!seen.containsKey(x)){seen.put(x,true);
        System.out.print(x+" ");}
    }
}
// Expected output: 1 2 3

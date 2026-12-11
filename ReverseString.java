import java.util.*;

// Practice example: ReverseString
// Time: O(n); auxiliary space: O(n)
public class ReverseString {
    
    public static void main(String[] args) {
        // Demonstrate the algorithm with sample data.
        String s="hello";
        StringBuilder b=new StringBuilder();
        for(int i=s.length()-1;i>=0;i--) b.append(s.charAt(i));
        System.out.println(b);
    }
}
// Expected output: olleh

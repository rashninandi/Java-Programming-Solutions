import java.util.*;

// Practice example: Palindrome
// Time: O(n); auxiliary space: O(1)
public class Palindrome {
    
    public static void main(String[] args) {
        // Demonstrate the algorithm with sample data.
        String s="madam";
        boolean ok=true;
        for(int i=0,j=s.length()-1;i<j;i++,j--) if(s.charAt(i)!=s.charAt(j)){ok=false;break;} System.out.println(ok);
    }
}
// Expected output: true

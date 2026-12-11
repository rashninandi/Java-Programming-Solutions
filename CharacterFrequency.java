import java.util.*;

// Practice example: CharacterFrequency
// Time: O(n) expected; auxiliary space: O(n)
public class CharacterFrequency {
    
    public static void main(String[] args) {
        // Demonstrate the algorithm with sample data.
        String s="banana";
        Map<Character,Integer> m=new LinkedHashMap<>();
        for(char c:s.toCharArray()) m.put(c,m.getOrDefault(c,0)+1);
        System.out.println(m);
    }
}
// Expected output: {b=1, a=3, n=2}

import java.util.*;

// Practice example: BubbleSort
// Time: O(n^2); auxiliary space: O(1)
public class BubbleSort {
    
    public static void main(String[] args) {
        // Demonstrate the algorithm with sample data.
        int[] a={5,2,4,1};
        for(int i=0;i<a.length-1;i++) for(int j=0;j<a.length-i-1;j++) if(a[j]>a[j+1]){int t=a[j];a[j]=a[j+1];a[j+1]=t;} System.out.println(Arrays.toString(a));
    }
}
// Expected output: [1, 2, 4, 5]

import java.util.*;

// Practice example: BinarySearch
// Time: O(log n); auxiliary space: O(1)
public class BinarySearch {
    
    public static void main(String[] args) {
        // Demonstrate the algorithm with sample data.
        int[] a={1,3,5,7,9};
        int target=7,l=0,r=a.length-1,ans=-1;
        while(l<=r){int m=l+(r-l)/2;
        if(a[m]==target){ans=m;break;} if(a[m]<target) l=m+1;
        else r=m-1;} System.out.println(ans);
    }
}
// Expected output: 3

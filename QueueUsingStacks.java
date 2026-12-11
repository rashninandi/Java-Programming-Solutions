import java.util.*;

// Practice example: QueueUsingStacks
// Time: O(1) amortized per operation; auxiliary space: O(n)
public class QueueUsingStacks {
    Deque<Integer> in=new ArrayDeque<>(), out=new ArrayDeque<>();
    void add(int x){in.push(x);}
    int remove(){if(out.isEmpty()) while(!in.isEmpty()) out.push(in.pop()); return out.pop();}
    public static void main(String[] args) {
        // Demonstrate the algorithm with sample data.
        QueueUsingStacks q=new QueueUsingStacks();
        q.add(10);q.add(20);System.out.println(q.remove());System.out.println(q.remove());
    }
}
// Expected output: 10 / 20

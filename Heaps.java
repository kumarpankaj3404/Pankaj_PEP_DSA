import java.util.*;

public class Heaps {
    public static void main(String[] args) {
        PriorityQueue<Integer> minHeap = new PriorityQueue<>();
        minHeap.add(5);
        minHeap.add(1);
        minHeap.add(3);
        minHeap.add(2);
        minHeap.add(4);
        minHeap.add(0);

        while(!minHeap.isEmpty()) {
            System.out.println(minHeap.poll());
        }
    }
}

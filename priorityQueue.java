package jcf;
import java.util.Comparator;
import java.util.PriorityQueue;
public class priorityQueue {
    public static void main(String[] args) {
         PriorityQueue<Integer> pq=new PriorityQueue<>();
        pq.offer(24);
        pq.offer(36);
        pq.offer(12);
        pq.offer(22);
        System.out.println(pq);
        System.out.println(pq.poll());
        System.out.println(pq);
        System.out.println(pq.peek());

  PriorityQueue<Integer> pq2=new PriorityQueue<>(Comparator.reverseOrder());
        pq2.offer(24);
        pq2.offer(36);
        pq2.offer(12);
        pq2.offer(22);
        System.out.println(pq2);
        System.out.println(pq2.poll());
        System.out.println(pq2);
        System.out.println(pq2.peek()); 




    }
}

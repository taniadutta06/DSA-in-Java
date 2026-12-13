package jcf;
import java.util.ArrayDeque;
public class arraydeque {
    public static void main(String[] args) {
        ArrayDeque<Integer> adq=new ArrayDeque<>();
        adq.offer(20);
        adq.offerFirst(30);
        adq.offerLast(40);
        System.out.println(adq);
        /* adq.pollFirst();
        adq.pollLast();
        System.out.println(adq); */
        System.out.println(adq.peek());
        System.out.println(adq.peekFirst());
        System.out.println(adq.peekLast());
    }
}

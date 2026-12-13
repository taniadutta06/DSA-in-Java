package jcf;
import java.util.HashSet;
import java.util.Set;
public class hashset {
    public static void main(String[] args) {
        Set<Integer> s=new HashSet<>();
    s.add(20);
    s.add(30);
    s.add(40);
    s.add(10);
    // System.out.println(s);
    s.remove(40);
    System.out.println(s);
    System.out.println(s.isEmpty());
    System.out.println(s.contains(10));
    System.out.println(s.size());
    }
    
    
}

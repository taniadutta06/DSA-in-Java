package jcf;
import java.util.LinkedHashSet;
import java.util.Set;
public class linkedhashset {
    public static void main(String[] args) {
        Set<Integer> s=new LinkedHashSet<>();
    s.add(20);
    s.add(30);
    s.add(40);
    s.add(10);
   System.out.println(s);
    s.remove(40);
    System.out.println(s);
    System.out.println(s.isEmpty());
    System.out.println(s.contains(10));
    System.out.println(s.size());
    }
    
}

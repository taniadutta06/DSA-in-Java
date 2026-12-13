package jcf;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Comparator;
/* import java.util.Set;
import java.util.HashSet; */
import java.util.List;
public class customclass {
    public static void main(String[] args) {
        /* Set<student> studentSet=new HashSet<>();
        studentSet.add(new student("Anuj", 1));
        studentSet.add(new student("Tanuj", 2));
        studentSet.add(new student("Shubhi", 2));
        studentSet.add(new student("Gungun", 4));
        System.out.println(studentSet);
         */
        List<student> list=new ArrayList<>();
        list.add(new student("Tania", 12));
        list.add(new student("Tanuja", 14));
        list.add(new student("Shubhi", 15));
        list.add(new student("Sia", 15));
        list.add(new student("Isha", 16));
       Collections.sort(list, new Comparator<student>() {
        @Override
        public int compare(student o1, student o2){
                 return o1.name.compareTo(o2.name);
        }
       }
    
    );
        System.out.println(list);

    }
}

package jcf;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
public class arraylist{
        public static void main(String[] args){
           List<Integer> student=new ArrayList<>();
           student.add(1);
           student.add(2);
           System.out.println(student);
           student.add(2,3);
           System.out.println(student);

           List<Integer> newList=new ArrayList<>();
           newList.add(20);
          newList.add(30);
          System.out.println(newList);
          student.addAll(newList);
          System.out.println(student);
           
          System.out.println(student.remove(2));
          System.out.println(student);
          System.out.println(student.remove(Integer.valueOf(20)));
          System.out.println(student);
          /* student.clear();
          System.out.println(student); */
        student.set(2, 100);
        System.out.println(student);
        System.out.println(student.contains(100));

        for(int i=0; i<student.size();i++){
            System.out.println("Element is:"+student.get(i));
        }
        for (Integer e : student) {
            System.out.println("foreach element:"+e);
        }
        Iterator<Integer> it=student.iterator();
        while(it.hasNext()){
            System.out.println("via iterator:"+it.next());
        }

        }
}
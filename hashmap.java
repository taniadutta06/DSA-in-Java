<<<<<<< HEAD

import java.util.HashMap;
import java.util.Map;
public class hashmap {
    public static void main(String[] args) {
        Map<String, Integer> numbers=new HashMap<>();
        numbers.put("Tania", 1);
        numbers.put("Shubhi", 2);
        numbers.put("Tanuja", 3);
        numbers.put("Sia", 4);
        numbers.put("Gungun", 5);
    //    System.out.println(numbers);
    //    numbers.putIfAbsent("Tanuja",4);
    //   numbers.put("Tanuja", 4);
    //   System.out.println(numbers);
   //iterator
   for(Map.Entry<String,Integer> e: numbers.entrySet()){
    System.out.println(e);
    System.out.println(e.getKey());
    System.out.println(e.getValue());
   }

for(String key: numbers.keySet()){
      System.out.println(key);
}
for(Integer value: numbers.values()){
    System.out.println(value);
}

    }
    
=======

import java.util.HashMap;
import java.util.Map;
public class hashmap {
    public static void main(String[] args) {
        Map<String, Integer> numbers=new HashMap<>();
        numbers.put("Tania", 1);
        numbers.put("Shubhi", 2);
        numbers.put("Tanuja", 3);
        numbers.put("Sia", 4);
        numbers.put("Gungun", 5);
    //    System.out.println(numbers);
    //    numbers.putIfAbsent("Tanuja",4);
    //   numbers.put("Tanuja", 4);
    //   System.out.println(numbers);
   //iterator
   for(Map.Entry<String,Integer> e: numbers.entrySet()){
    System.out.println(e);
    System.out.println(e.getKey());
    System.out.println(e.getValue());
   }

for(String key: numbers.keySet()){
      System.out.println(key);
}
for(Integer value: numbers.values()){
    System.out.println(value);
}

    }
    
>>>>>>> 391f90a1575b6783a167a930ba52213c08c7c54b
}
package jcf;
import java.util.Stack;
public class stack {
    public static void main(String[] args) {
        Stack<String> animal=new Stack<>();
        animal.push("lion");
        animal.push("tiger");
        animal.push("cat");
        animal.push("dog");
        System.out.println(animal);
        System.out.println(animal.peek());
        animal.pop();
 System.out.println(animal);
    }
}

package StriversSheet;
import java.util.Scanner;
public class Recur1toN {
    
    static void numbers(int n,int i){
        if(i>n){
            return;
        }
        System.out.println(i);
        i++;
        numbers(n,i);
    }
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        System.out.println("Enter n value:");
        int n=sc.nextInt();
        numbers(n,1);
        sc.close();
    }
}

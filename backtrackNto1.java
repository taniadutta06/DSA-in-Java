package StriversSheet;

import java.util.Scanner;

public class backtrackNto1 {
    static void numbers(int i,int n){
        if(i>n){
            return;
        }
        numbers(i+1,n);
        System.out.println(i);
}
   public static void main(String[] args) {
    Scanner sc=new Scanner(System.in);
    System.out.println("value:");
    int n=sc.nextInt();
    numbers(1,n);
    sc.close();
   }
}


package StriversSheet;

import java.util.Scanner;

public class Backtrack1toN {
    static void numbers(int i,int n){
        if(i<1){
            return;
        }
        numbers(i-1,n);
        System.out.println(i);
    }
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        System.out.println("value:");
        int n=sc.nextInt();
        numbers(n,n);
        sc.close();
    }
}

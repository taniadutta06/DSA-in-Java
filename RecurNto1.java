package StriversSheet;

import java.util.Scanner;

public class RecurNto1 {
    static void numbers(int n){
        if(n==1){
            return;
        }
        System.out.println(n);
        n--;
        numbers(n);
    }
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        System.out.println("enter value of n:");
        int n=sc.nextInt();
        numbers(n);
        sc.close();
    }
}

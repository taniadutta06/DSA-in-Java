package StriversSheet;

import java.util.Scanner;

public class Recursion1 {
    static void printname(String name, int n){
        if(n==5){
            return ;
        }
        System.out.println(name);
       n++;
        printname(name, n);
    }
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        System.out.println("Enter your name:");
        String name=sc.nextLine();
       printname(name, 0);
sc.close();
    }
}

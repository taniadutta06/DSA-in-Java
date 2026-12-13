package StriversSheet;

import java.util.Scanner;

public class revanarray {
    static void swap(int[] arr,int a, int b) {
    int temp = arr[a];
    arr[a] = arr[b];
    arr[b] = temp;
}
    static void reverse(int[] arr, int l , int r){
        if(l>=r){
            return;
        }
        swap(arr,l, r);
        reverse(arr,l+1, r-1);
    } 
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        int[] arr=new int[3];
        System.out.println("Enter an array:");
        for(int i=0;i<arr.length;i++){
               arr[i]=sc.nextInt();
        }
        reverse(arr,0,arr.length-1);
        for(int e: arr){
            System.out.println(e);
        }
        sc.close();
    }
}

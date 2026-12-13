package StriversSheet;

import java.util.Scanner;

public class onepointerrev {
    static void swap(int[] arr,int a, int b){
        int temp;
        temp=arr[a];
        arr[a]=arr[b];
        arr[b]=temp;
    }
    static void onep(int[] arr, int i)
    {
        if(i==Math.floorDiv(arr.length,2)){
            return;
        }
        swap(arr,i,arr.length-i-1);
        onep(arr,i+1);
    }
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        int[] a=new int[3];
        for(int i=0;i<a.length;i++){
            a[i]=sc.nextInt();
                }
        onep(a,0);
        for(int e:a){
            System.out.println(e);
        }    
        sc.close();
}    
    }
    

package StriversSheet.Arrays;
import java.util.PriorityQueue;
import java.util.Scanner;
public class kthLargest {
    static int kth(int[] nums,int k){
        PriorityQueue<Integer> pq=new PriorityQueue<>();
        for(int num:nums){
            pq.offer(num);
            if(pq.size()>k){
                 pq.poll();
            }
        }
        return pq.peek();
    }
     public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        int n,k;
        System.out.println("Enter length of array:");
        n=sc.nextInt();
        System.out.println("Enter k's value:");
        k=sc.nextInt();
        int[] nums=new int[n];
        System.out.println("Enter the values in an array:");
        for(int i=0;i<n;i++){
            nums[i]=sc.nextInt();
        }
        System.out.println("The kth Largest element from the array is:"+kth(nums,k));
        sc.close();
     }
}


package StriversSheet;
import java.util.Scanner;
public class pararecursum1toN {
    static int sum(int n,int i,int s){
        if(i>n){
            return s;
        }
        s=s+i;
        return sum(n,i+1,s);
    }
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        System.out.println("enter value:");
        int n=sc.nextInt();
        System.out.println(sum(n,1,0));
        sc.close();
    }
}

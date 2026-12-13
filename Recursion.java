package StriversSheet;

public class Recursion {
    int count=0;
    public void f()
    {
        if(count>4)
            return;
        else
        {
            System.out.println(count);
            count++;
            f();
        }
    }
    public static void main(String[] args) {
        Recursion recur=new Recursion();
        recur.f();
    }
}

package StriversSheet;
import java.util.Scanner;

public class palindrom {

    static boolean palindromecom(char[] arr, int i) {

        if (i >= arr.length / 2) {
            return true;
        }

        else if (arr[i] == arr[arr.length - i - 1]) {
            return palindromecom(arr, i + 1);
        }

        else {
            return false;
        }
    }

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        System.out.println("Enter a string:");
        String s = sc.nextLine();

        char[] ar = s.toCharArray();

        System.out.println(palindromecom(ar, 0));

        sc.close();
    }
}

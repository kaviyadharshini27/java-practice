import java.util.Scanner;
import java.lang.System;
class program5 {
    //WAP to find the greatest of two numbers using ternary operator
    public static void main(String args[])
    { 
        Scanner Sc = new Scanner(System.in);
        int a = Sc.nextInt();
        int b = Sc.nextInt();
        String result = a>b ? "A is greater" : b>a ? "b is greater" : "both are equal";
        System.out.print(result);
    }
}


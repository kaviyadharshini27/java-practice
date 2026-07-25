import java.util.Scanner;
import java.lang.System;
class program2 {
    public static void main(String args[])
    {
        Scanner Sc = new Scanner(System.in);
        int a = Sc.nextInt();
        int b = Sc.nextInt();
        int c = Sc.nextInt();
        int d = a*b*c;
        int e = a+b+c;
        System.out.print(d/e);

    }
}
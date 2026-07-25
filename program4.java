import java.util.Scanner;
import java.lang.System;
class program4 {
    public static void main(String args[]){
        Scanner scan = new Scanner(System.in);
        int mark = scan.nextInt();
        if (mark > 35){
            System.out.println("pass");
        }
        else{
            System.out.println("fail");
        }
    }
}



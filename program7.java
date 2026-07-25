import java.util.Scanner;
import java.lang.System;
//array of integers with size 10 and taking input from user
// storing it in the array and displaying the elements of the array
class program7 {
    public static void main(String args[]){ 
        Scanner Sc = new Scanner(System.in);
// declaring an array of integers with size 10
        int[] marks = new int[10];
// taking input from user and storing it in the array
        for(int i=0; i<10; i++){
            marks[i] = Sc.nextInt();
        }
//displaying the elements of the array
        System.out.println("Array elements are:");
        for(int i=0; i<10; i++){
            System.out.println(marks[i]);
        }
    }
}
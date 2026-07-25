import java.util.Scanner;
public class program16 {
 void oddoreven(int num){
    if(num%2==0){
        System.out.println("the number is even");
    }else{
        System.out.println("the number is odd");
    }
}
public static void main(String args[]){
    Scanner Sc = new Scanner(System.in);
    int number = Sc.nextInt();
    program16 display = new program16();
    display.oddoreven(number);
}
    
}

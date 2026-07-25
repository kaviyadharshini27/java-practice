import java.util.Scanner;
public class program17 {
    String school(int score){
        if(score>=35){
            return "pass";
        }
        else{
            return "fail";
        }
    }
    public static void main(String[] args){
        Scanner Sc = new Scanner(System.in);
        int score = Sc.nextInt();
        program17 obj1 = new program17();
        String result = obj1.school(score);
        System.out.println(result);

    }
}

//using return type

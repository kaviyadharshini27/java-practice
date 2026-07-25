import java.util.Scanner;

public class program29 {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        System.out.print("Enter input: ");
        String s = sc.nextLine();

        String result = "";
        int i = 0;

        while (i < s.length()) {

            char ch = s.charAt(i);
            i++;

            String num = "";

            while (i < s.length() && Character.isDigit(s.charAt(i))) {
                num += s.charAt(i);
                i++;
            }

            int count = Integer.parseInt(num);

            for (int j = 1; j <= count; j++) {
                result += ch;
            }
        }

        System.out.println("Output: " + result);
    }
}

//.......program to display the output of a string in the format of character followed by number of times it is repeated. 
// For example, if the input is "a3b2c4", the output will be "aaabbcccc".......
//.......The program uses a while loop to iterate through the input string and constructs the output string based on the character and its corresponding count.
//  It checks for digits to determine how many times to repeat each character and builds the final result accordingly.
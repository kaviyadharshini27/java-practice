public class program30 {
    public static void main(String[] args) {
        String s = "abcdabcd";
        String result = "";
        int i = 0;
// The program iterates through the input string and constructs the output string based on the character and its corresponding count.
        while (i < s.length()) {
            char ch = s.charAt(i);
            i++;
// It checks for digits to determine how many times to repeat each character and builds the final result accordingly.
            String num = "";
// If there are no digits following the character, it defaults to repeating the character once.
            while (i < s.length() && Character.isDigit(s.charAt(i))) // The program uses a while loop to check for digits following the character and constructs the num string accordingly.
                {
                num += s.charAt(i);
                i++;
            }
// The program uses a ternary operator to check if the num string is empty. If it is empty, it assigns a default count of 1; otherwise, it parses the number from the string.
            int count = num.isEmpty() ? 1 : Integer.parseInt(num);
// The program then uses a for loop to append the character to the result string the specified number of times.
            for (int j = 1; j <= count; j++) // The program appends the character to the result string the specified number of times.
                 {
                result += ch;
            }
        }
// Finally, the program prints the constructed result string.
        System.out.println("Output: " + result);
    }
}

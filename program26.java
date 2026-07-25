public class program26 {
    public static void main(String[] args) {
        String b = "EntrE tHE cODE    ";
        b = b.toLowerCase();
        System.out.print(b);
        System.out.println();
       
        for (int i = 0; i < b.length(); i++) {
            if (b.charAt(i) == ' ') {
                System.out.print(" ");
            } else {
                System.out.print((char) (b.charAt(i) - 32));
            }
        }
        }
}
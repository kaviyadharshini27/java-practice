
public class program19 {
    public static void main(String[] args) {
        // 'W' pattern
       int n =9 ;
        int mid = n / 2;
        for (int i = 0; i < n; i++) {
            for (int j = 0; j < n; j++) {
                if (j == 0 || j == n - 1 || i == j && i >= mid || i + j == n - 1 && i >= mid)
                    System.out.print("*");
                else
                    System.out.print(" ");
            }
            System.out.println();
        }
    }
}

\\*       *
\\*       *
\\*       *
\\*       *
\\*   *   *
\\*  * *  *
\\* *   * *
\\**     **
\\*       *

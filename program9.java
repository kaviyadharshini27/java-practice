public class program9 {
    public static void main(String args[]){
        for(int j = 1; j <= 10; j++){
            for(int i = 1; i <= j; i++){
                System.out.print("*");
            }
            System.out.println();
        }
        for(int j = 9; j >= 1; j--){
            for(int i = 1; i <= j; i++){
                System.out.print("*");
            }
            System.out.println();
        }  
    }
}

// pattern of stars in increasing and decreasing order
// *
// **
// ***
// ****
// *****
// ****
// ***
// **
// *

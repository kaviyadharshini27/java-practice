public class program14 {
    void sum(int a,int b){
        System.out.println("A:"+a);
        System.out.println("B:"+b);
        System.out.println("Sum:"+(a+b));
        System.out.println("Difference:"+(a-b));
        System.out.println("Product:"+(a*b));
        System.out.println("Quotient:"+(a/b));
        System.out.println("Remainder:"+(a%b));
    }
    public static void main(String[] args) {
        program14 display = new program14();
        display.sum(10, 5);
    }
}

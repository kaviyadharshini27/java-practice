public class program13{
    int apple_price=500;
    int apple_count=5;
    void total_money(){
        System.out.println("the Total Amount is "+apple_price*apple_count);
    }
    public static void main(String[] args) {
        program13 obj1 = new program13();
        obj1.total_money();

}
}
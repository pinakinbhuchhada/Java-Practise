public class LogicalOperation{
    public static void main(String[] args) {
        
        int x = 7;
        int y = 5;
        int a = 5;
        int b = 9;

        boolean result = x>y && a<b ;
        System.out.println(result);

        System.out.println("Trying not operator!");

        System.out.println(!result);

    }
}
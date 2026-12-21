public class ConditionalStatement{
    public static void main(String[] args) {
        int x = 7;
        int y = 8;
        int z = 9;

        if(x>y && x>z)
            System.out.println("X is greatest");
        
        else if(y>z)
            System.out.println("y is greatest");

        else
            System.out.println("z is greatest");
    }
}
public class Casting{
    public static void main(String[] args) {

        //in range of byte
        int a = 12;
        byte b = (byte) a;
        System.out.println(b);

        // out of range

        int c = 257;
        byte d = (byte) c;
        System.out.println(d);

        System.out.println("Now with the float and int");

        float f = 5.9f;
        int e = (int) f;

        System.out.println(e);

         
    }
}
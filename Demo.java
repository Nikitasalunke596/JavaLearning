public class Demo {
 public static void main(String[] args) {
    System.out.println("Hello world");
    System.out.println("Welcome to Github");
    System.out.println("Java Learning ");
    System.out.println("Your the best ");


    // Datatype and variables
    // integer --> byte, short, int, long
    // Binary(base 2), Octal(base 8), Hexadecimal(base 16) number Sytem
    //byte a = 5;
    //byte a = 0b101; //Binary no. write 0b for binary no.
    //byte a = 07; //octal no. write 0 for octal no.
    byte a = 0xA; //Hexadecimal no. write 0x for hexacimal no. range 0-15 create simple symbol for 11 to 15 like A,B,C,D,E,F 
    short b = 10;
    int c = 4000;
    //long d = 10000;
    long k = 10_00_08_76_54_3L; //underscore and last L use for the read data seperately

    // Real number
    float f=10.54f; //single pricision
    double g =23.0987; //double pricision

    // Characters
    char h = 'a';

    // Boolean
    boolean bool = false;

    System.out.println("Integer values -->"+ a + "," + b + "," + c + "," + k + ","); 
    System.out.println("Floating values --> " + f + "," + g);
    System.out.println("Character values --> " + h);
    System.out.println("Boolean values --> " + bool);
   }
}

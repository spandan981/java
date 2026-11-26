import java.util.Scanner;

public class ScannerExample {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        // next() - reads a single word
        System.out.print("Enter a word: ");
        String word = sc.next(); 							// e.g. Hello
        System.out.println("You entered (next): " + word);

      
        // nextLine() - reads full line
        System.out.print("Enter a full line: ");
        String line = sc.nextLine(); 					// e.g. Welcome to Java
        System.out.println("You entered (nextLine): " + line);

     // nextInt()
        System.out.print("Enter an integer: ");
        int num = sc.nextInt(); 						// e.g. 25
        System.out.println("You entered (nextInt): " + num);

        // nextDouble()
        System.out.print("Enter a double: ");
        double dbl = sc.nextDouble(); 					// e.g. 12.34
        System.out.println("You entered (nextDouble): " + dbl);

        // nextFloat()
        System.out.print("Enter a float: ");
        float flt = sc.nextFloat();						 // e.g. 9.5f
        System.out.println("You entered (nextFloat): " + flt);

        // nextLong()
        System.out.print("Enter a long: ");
        long lng = sc.nextLong(); 						// e.g. 123456789
        System.out.println("You entered (nextLong): " + lng);
        
      // nextShort()
        System.out.print("Enter a short: ");
        short sht = sc.nextShort();					 // e.g. 123
        System.out.println("You entered (nextShort): " + sht);

        // nextByte()
        System.out.print("Enter a byte: ");
        byte b = sc.nextByte(); 						// e.g. 10
        System.out.println("You entered (nextByte): " + b);

        // nextBoolean()
        System.out.print("Enter true or false: ");
        boolean bool = sc.nextBoolean(); 				// e.g. true
        System.out.println("You entered (nextBoolean): " + bool);

        sc.close();
    }
}
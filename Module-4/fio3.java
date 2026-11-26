import java.io.*;
import java.util.*;

class fio3 {

    public static void main(String[] args) throws Exception {

        FileOutputStream out = new FileOutputStream("gitam.txt");

        Scanner scr = new Scanner(System.in);

        int c;

        // Read the first character entered by the user
        c = scr.next().charAt(0);

        // Write the character to the file
        out.write(c);

        out.close();
        scr.close();
    }
}
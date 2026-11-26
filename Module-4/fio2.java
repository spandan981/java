import java.io.*;

class fio2 {

    public static void main(String[] args) throws Exception {

        FileInputStream in = new FileInputStream("hai.txt");

        int c;

        while ((c = in.read()) != -1) {
            System.out.println((char) c);
        }

        in.close();
    }
}
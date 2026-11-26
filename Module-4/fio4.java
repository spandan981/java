import java.io.*;

class fio4 {

    public static void main(String[] args) throws Exception {

        FileInputStream in = new FileInputStream("hai.txt");

        FileOutputStream out = new FileOutputStream("output.txt");

        int c;

        c = in.read();

        while ((c = in.read()) != -1) 
        {
            out.write(c);
        }

        in.close();
        out.close();
    }
}
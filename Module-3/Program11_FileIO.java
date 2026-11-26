import java.io.*;
public class Program11_FileIO 
{
    public static void main(String[] args) 
    {
        String fileName = "students.txt";
        // ---------- Writing to File ----------
        System.out.println("----- Writing to File -----");
        try {
            FileWriter fw = new FileWriter(fileName);
            BufferedWriter bw = new BufferedWriter(fw);
            bw.write("101, Asha, 88");
            bw.newLine();
            bw.write("102, Ravi, 72");
            bw.newLine();
            bw.write("103, Sneha, 95");
            bw.close();
            System.out.println("Student records written successfully.");

        } catch (IOException e) {
            System.out.println("Error: " + e.getMessage());
        }
        // ---------- File Class ----------
        System.out.println("\n----- File Information -----");
        File file = new File(fileName);
        System.out.println("File exists: " + file.exists());
        System.out.println("File name: " + file.getName());
        System.out.println("File size: " + file.length() + " bytes");
        // ---------- Reading from File ----------
        System.out.println("\n----- Reading from File -----");
        try {
            FileReader fr = new FileReader(fileName);
            BufferedReader br = new BufferedReader(fr);
            String line;
            while ((line = br.readLine()) != null) {
                System.out.println(line);
            }
            br.close();
        } catch (IOException e) {
            System.out.println("Error: " + e.getMessage());
        }
        // ---------- Deleting File ----------
        System.out.println("\n----- Deleting File -----");
        if (file.delete()) 
        {
            System.out.println("File deleted successfully.");
        } else 
        {
            System.out.println("File could not be deleted.");
        }
    }
}

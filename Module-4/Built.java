import java.util.Scanner;  // Import statement

class Built {
    public static void main(String args[]) {

        // Creating Scanner object
        Scanner sc = new Scanner(System.in);

        // Reading roll number from the user
        System.out.println("Enter your rollno:");
        int rollno = sc.nextInt();

        // Displaying roll number
        System.out.println("Rollno: " + rollno);

        sc.close();
    }
}


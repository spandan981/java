import java.util.Scanner;
public class Lab2 {
    public static void main(String[] args) 
    {
    Scanner sc = new Scanner(System.in);

        while (true) {

            System.out.print("Enter Roll Number: ");
            int roll_no = sc.nextInt();
            sc.nextLine(); // Consume the newline

            System.out.print("Enter Student Name: ");
            String name = sc.nextLine();

            System.out.print("Enter Attendance Percentage: ");
            int attendance = sc.nextInt();

            // if-else
            if (attendance >= 75) 
            {
                System.out.println("Attendance Status: Eligible");
            } 
            else 
            {
                System.out.println("Attendance Status: Not Eligible, Please contact HoD");

                System.out.print("Would you like to exit? (Y/N): ");
                char choice = sc.next().charAt(0);

                if (choice == 'Y' || choice == 'y')
                    break;
                else
                    continue;
            }

            // while loop
            System.out.println("\nList of Courses:");
            String[] subjects = {"Java", "Python", "C", "COA", "CN"};

            int i = 0;
            while (i < subjects.length) {
                System.out.println(subjects[i]);
                i++;
            }

            // for loop
            int[] marks = new int[5];
            System.out.println("\nEnter Marks of 5 Subjects:");

            for (int k = 0; k < 5; k++) {
                System.out.print(subjects[k] + ": ");
                marks[k] = sc.nextInt();
            }

            // Enhanced for loop
            int sum = 0;
            for (int mark : marks) {
                sum += mark;
            }
            float percentage = (sum / 500.0f) * 100;

            // do-while loop with break
            int j = 1;
            System.out.println("\nCountdown to announce the result:");
            do {
                if (j == 4)
                    break;
                System.out.println(j + "...");
                j++;
            } while (j <= 5);

            // Result
            System.out.println("\n----- Student Report -----");
            System.out.println("Roll Number : " + roll_no);
            System.out.println("Student Name: " + name);
            System.out.println("Total Marks : " + sum);
            System.out.println("Percentage  : " + percentage);

            // Enhanced switch
            switch ((int) percentage / 10) {
                case 10, 9 -> System.out.println("Grade: A+");
                case 8 -> System.out.println("Grade: A");
                case 7 -> System.out.println("Grade: B");
                case 6 -> System.out.println("Grade: C");
                case 5 -> System.out.println("Grade: D");
                default -> System.out.println("Grade: F");
            }
            // Exit option
            System.out.print("\nWould you like to exit? (Y/N): ");
            char choice = sc.next().charAt(0);

            if (choice == 'Y' || choice == 'y')
                break;
        }
        System.out.println("\nThank You!");
    }
}
public class StudentMarksDemo 
{
      public static void main(String[] args) 
   {
        int marks = 80;
        int bonus = 5;
        boolean attendance = true;
        // ---------- Arithmetic Operators ----------
        int totalMarks = marks + bonus;
        int difference = marks - bonus;
        int doubleMarks = marks * 2;
        int halfMarks = marks / 2;
        int remainder = marks % 7;

        System.out.println("---- Arithmetic Operators ----");
        System.out.println("Marks + Bonus = " + totalMarks);
        System.out.println("Marks - Bonus = " + difference);
        System.out.println("Marks * 2 = " + doubleMarks);
        System.out.println("Marks / 2 = " + halfMarks);
        System.out.println("Marks % 7 = " + remainder);

        // ---------- Relational Operators ----------
        System.out.println("\n---- Relational Operators ----");
        System.out.println("Marks > 50 : " + (marks > 50));
        System.out.println("Marks == 80 : " + (marks == 80));

        // ---------- Logical Operators ----------
        boolean eligible = (marks >= 50) && attendance;
        boolean needsImprovement = (marks < 35) || !attendance;

        System.out.println("\n---- Logical Operators ----");
        System.out.println("Eligible to Pass : " + eligible);
        System.out.println("Needs Improvement : " + needsImprovement);

        // ---------- Bitwise Operators ----------
        int a = 6;   //0110
        int b = 3;   //0011

        System.out.println("\n---- Bitwise Operators ----");
        System.out.println("a & b  = " + (a & b));     // AND
        System.out.println("a | b  = " + (a | b));     // OR
        System.out.println("a ^ b  = " + (a ^ b));     // XOR
        System.out.println("~a     = " + (~a));        // NOT
        System.out.println("a << 1 = " + (a << 1));    // Left Shift
        System.out.println("a >> 1 = " + (a >> 1));    // Right Shift
        
        // ---------- Assignment Operators ----------
        int score = marks;
        score += bonus;
        System.out.println("After =+" +score);
        score -= 5;
        System.out.println("After -= : " + score);
        score *= 2;
        System.out.println("After *= : " + score);
        score /= 5;
        System.out.println("After /= : " + score);
        score %= 7;
        System.out.println("After %= : " + score);

        // ---------- Unary Operators ----------
        System.out.println("\n---- Unary Operators ----");
        System.out.println("Marks = " + marks);
        System.out.println("++Marks = " + (++marks));
        System.out.println("--Marks = " + (--marks));
     
    }
}
public class TypeCastingDemo 
{
    public static void main(String[] args) 
    {
        // Student details
        int marks = 82;
        int scholarship = 1500;
        // ---------- Implicit Type Casting (Widening) ----------
        double totalScholarship = scholarship;
        
        // ---------- Explicit Type Casting (Narrowing) ----------
        double percentage = 82.75;
        int roundedMarks = (int) percentage;
        // ---------- Ternary Operator ----------
        String result = (marks >= 75) ? "Scholarship Eligible" : "Not Eligible";
        // ---------- Display Output ----------
        System.out.println("----- Type Casting -----");
        System.out.println("Scholarship Amount (int): " + scholarship);
        System.out.println("Scholarship Amount (double): " + totalScholarship);
    
        System.out.println("\nPercentage (double): " + percentage);
        System.out.println("Rounded Marks (int): " + roundedMarks);
        System.out.println("\n----- Ternary Operator -----");
        System.out.println("Marks: " + marks);
        System.out.println("Result: " + result);

    }
}
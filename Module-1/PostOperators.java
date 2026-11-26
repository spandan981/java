public class PostOperators{
    public static void main(String[] args) 
    {
        // --- 1. PRE-INCREMENT (++x) ---
        int a = 10;
        int resultPreInc = ++a; // Increments 'a' to 11 first, then assigns 11 to result
        System.out.println("Pre-Increment:  a = " + a + ", result = " + resultPreInc); 
        // Output: a = 11, result = 11

        // --- 2. POST-INCREMENT (x++) ---
        int b = 10;
        int resultPostInc = b++; // Assigns 10 to result first, then increments 'b' to 11
        System.out.println("Post-Increment: b = " + b + ", result = " + resultPostInc); 
        // Output: b = 11, result = 10

        System.out.println("----------------------------------------");

        // --- 3. PRE-DECREMENT (--x) ---
        int c = 10;
        int resultPreDec = --c; // Decrements 'c' to 9 first, then assigns 9 to result
        System.out.println("Pre-Decrement:  c = " + c + ", result = " + resultPreDec); 
        // Output: c = 9, result = 9

        // --- 4. POST-DECREMENT (x--) ---
        int d = 10;
        int resultPostDec = d--; // Assigns 10 to result first, then decrements 'd' to 9
        System.out.println("Post-Decrement: d = " + d + ", result = " + resultPostDec); 
        // Output: d = 9, result = 10
    }
}
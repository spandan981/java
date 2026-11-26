import java.util.Arrays;
public class StringsAndStringBuffer 
{
    public static void main(String[] args) {

        // ================= STRING CLASS =================
        System.out.println("----- STRING CLASS -----");
        // 1. Construction
        String s1 = "Hello";
        String s2 = new String("Hello");
        System.out.println("s1 = " + s1);
        System.out.println("s2 = " + s2);

        // 2. Comparison
        System.out.println("equals() = " + s1.equals(s2));
        System.out.println("equalsIgnoreCase() = "+"Java".equalsIgnoreCase("JAVA"));

        // 3. Searching
        String text = "Java Programming";
        System.out.println("indexOf(\"Java\") = " + text.indexOf("Java"));
        System.out.println("contains(\"Program\") = "+ text.contains("Program"));

        // 4. Case Conversion
        System.out.println("toUpperCase() = " + text.toUpperCase());
        System.out.println("toLowerCase() = " + text.toLowerCase());

        // 5. Split and Join
        String[] words = text.split(" ");
        System.out.println("split() = " + Arrays.toString(words));
        System.out.println("join() = " + String.join("-", words));

        // ================= STRINGBUFFER CLASS =================
        System.out.println("\n----- STRINGBUFFER CLASS -----");
        StringBuffer sb = new StringBuffer("Java");

        // 1. append()
        sb.append(" Programming");
        System.out.println("append() = " + sb);

        // 2. insert()
        sb.insert(4, " Core");
        System.out.println("insert() = " + sb);

        // 3. reverse()
        sb.reverse();
        System.out.println("reverse() = " + sb);

        // Restore original order
        sb.reverse();

        // 4. delete()
        sb.delete(4, 9);
        System.out.println("delete() = " + sb);

        // 5. replace()
        sb.replace(0, 4, "Python");
        System.out.println("replace() = " + sb);
    }
}
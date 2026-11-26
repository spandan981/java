import java.util.Arrays;
class ArraysDemo
{
    public static void main(String[] args)
    {
        int[] marks = {85, 60, 95, 70, 80};
        // 1. Sort the array
        Arrays.sort(marks);
        System.out.println("Sorted Elements are"+Arrays.toString(marks));
        // 2. Search for an element
        int pos = Arrays.binarySearch(marks, 80);
        System.out.println("Position of 80: " + pos);
        // 3. Fill the array with a value
        int[] numbers = new int[5];
        Arrays.fill(numbers, 10);
        System.out.println("Filled: " + Arrays.toString(numbers));
        // 4. Compare two arrays
        int[] a = {1, 2, 3};
        int[] b = {1, 2, 3};
        System.out.println("Arrays are equal: " + Arrays.equals(a, b));
    }
}

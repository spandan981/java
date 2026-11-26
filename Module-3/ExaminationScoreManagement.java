import java.util.Arrays;
import java.util.ArrayList;
import java.util.Vector;

public class ExaminationScoreManagement
{
    public static void main(String[] args)
    {
       int[] marks = {78, 85, 69, 92, 88};

        System.out.println("One-Dimensional Array:");
        System.out.println("Marks: " + Arrays.toString(marks));

        System.out.println("Number of subjects: " + marks.length);

        int[] copyMarks = marks;
        copyMarks[0] = 95;
        System.out.println("\nArray Reference Behaviour:");
        System.out.println("Original array: " + Arrays.toString(marks));
        System.out.println("Reference array: " + Arrays.toString(copyMarks));

        int[][] studentMarks ={{78, 85, 90},{65, 72, 80},{88, 91, 84}};
        System.out.println("\n2-dimensional Array:");
        for (int i = 0; i < studentMarks.length; i++)
        {
            System.out.println("Student "+(i + 1) + ": "+Arrays.toString(studentMarks[i]));
        }

        int[][] irregularMarks ={{80, 75},{90, 85, 88},{70, 65, 72, 78}};
        System.out.println("\nIrregular Array:");
        for (int i = 0; i < irregularMarks.length; i++)
        {
            System.out.println("Student " + (i + 1)+" wrote "+irregularMarks[i].length+
            " exams: "+ Arrays.toString(irregularMarks[i]));
        }

        int[] examScores = {76, 92, 68, 85, 80};
        System.out.println("\nArrays Utility Class:");
        System.out.println("Before sorting: "+ Arrays.toString(examScores));
        Arrays.sort(examScores);
        System.out.println("After sorting: "+ Arrays.toString(examScores));
        int position = Arrays.binarySearch(examScores, 85);
        System.out.println("Position of score 85: " + position);

        ArrayList<Integer> scoreList = new ArrayList<>();
        scoreList.add(75);
        scoreList.add(82);
        scoreList.add(91);

        System.out.println("\nArrayList:");
        System.out.println("Scores: " + scoreList);
        scoreList.add(88);
        System.out.println("After adding a score: " + scoreList);
        System.out.println("Number of scores: " + scoreList.size());

        Vector<Integer> scoreVector = new Vector<>();
        scoreVector.add(70);
        scoreVector.add(85);
        scoreVector.add(90);
        System.out.println("\nVector:");
        System.out.println("Scores: " + scoreVector);
        scoreVector.add(95);
        System.out.println("After adding a score: " + scoreVector);
        System.out.println("Number of scores: " + scoreVector.size());
    }
}

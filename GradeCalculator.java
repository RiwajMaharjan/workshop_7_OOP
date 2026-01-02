package workshop7;

public class GradeCalculator {

    // Calculate average grade of students
    public static double calculateAverage(int[] grades) {
        int total = 0;

        for (int grade : grades) {
            total += grade;
        }

        return total / (double) grades.length;
    }
}

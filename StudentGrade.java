import java.util.Scanner;

public class StudentGrade {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        double physics, chemistry, maths;

        System.out.print("Enter Physics marks: ");
        physics = input.nextDouble();

        System.out.print("Enter Chemistry marks: ");
        chemistry = input.nextDouble();

        System.out.print("Enter Maths marks: ");
        maths = input.nextDouble();

        double average = (physics + chemistry + maths) / 3;

        String grade, remarks;

        if (average >= 80) {
            grade = "A";
            remarks = "Level 4, above agency-normalized standards";
        } else if (average >= 70) {
            grade = "B";
            remarks = "Level 3, at agency-normalized standards";
        } else if (average >= 60) {
            grade = "C";
            remarks = "Level 2, below but approaching standards";
        } else if (average >= 50) {
            grade = "D";
            remarks = "Level 1, well below standards";
        } else if (average >= 40) {
            grade = "E";
            remarks = "Too below standards";
        } else {
            grade = "R";
            remarks = "Remedial standards";
        }

        System.out.println("Average Mark: " + average);
        System.out.println("Grade: " + grade);
        System.out.println("Remarks: " + remarks);

        input.close();
    }
}
package Day3;

public class StudentResult {
    public static void main(String[] args) {

        int marks = 75;
        boolean attendance = true;

        boolean result = (marks >= 40) && attendance;

        System.out.println("Student Passed: " + result);
    }
}


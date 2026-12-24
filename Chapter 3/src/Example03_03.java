public class Example03_03 {
    static void main(String[] args) {
        double score;
        String grade;
        IO.println("Program Calculate grade,");
        score = Double.parseDouble(IO.readln("Enter student score : "));
        if (score >= 80.0) grade = "A";
        else if (score >= 75.0) grade = "B+";
        else if (score >= 70.0) grade = "B";
        else if (score >= 65.0) grade = "C+";
        else if (score >= 60.0) grade = "C";
        else if (score >= 55.0) grade = "D+";
        else if (score >= 50.0) grade = "D";
        else grade = "F";
        IO.println("Student gradde is " + grade);
        IO.println("End Program.");
    }
}

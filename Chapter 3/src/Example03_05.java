public class Example03_05 {
    static void main(String[] args) {
        String grade;
        double level;
        grade = IO.readln("Enter you grade :");
        level = switch (grade) {
            case "A" -> 4.0;
            case "B" -> 3.0;
            case "C" -> 2.0;
            case "D" -> 1.0;
            case "F" -> 0.0;
            default -> (-1.0);
        };
        if (level == -1)
            IO.println("Grade error.");
        else
            IO.println("Grade : " + grade + "\nLevel = " + level);
    }
}

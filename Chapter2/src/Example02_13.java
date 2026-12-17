public class Example02_13 {
    static void main() {
        String name = "Somchai";
        int age = 33;
        float gpa = 3.12f;
        char grade ='A';
        IO.println("Student Info:");
        System.out.printf("Name %s\nAge : %d\n", name, age );
        System.out.printf("GPA : %f\nGrade Oop: %c\n", gpa,grade );

        String info;
        IO.println("\nStudent Info:");
        info = String.format("Name :%s\nAge : %d\nGPA : %f\nGrade Oop: %c",name,age,gpa,grade);
        IO.println(info);

    }
}

public class Example04_04 {
    public static  void startMain(){
        boolean done = true;
        String choice = "";
        String menu = "\n>>> Main Menu <<< \n 1. Cal Grade\n";
        menu += " 2. Chance Number\n 3. Exit\nSelect choice : ";
        do {
            choice = IO.readln(menu);
            switch (choice){
                case "1" : calGrade( ); break;
                case "2" : changeNumber(); break;
                case "3" : done = false; break;
                default:IO.println("No choice");
            }
        }while (done);
        IO.println("Exit Program.");
    }
    public static void calGrade() {
        int score ;
        score = Integer.parseInt(IO.readln("Enter your score : "));
        String output;
        output = "Score : " + score + ", got grade : " + getGrade(score);
        IO.println(output);
    }
    public static String getGrade(int score){
        String grade = "";
        if (score >= 80 ) grade = "A";
        else if (score >= 75) grade = "B+";
        else if (score >= 70) grade = "B";
        else if (score >= 65) grade = "C+";
        else if (score >= 60) grade = "C";
        else if (score >= 55) grade = "D+";
        else if (score >= 50) grade = "D";
        else grade = "F";
        return grade;
    }
    public static void changeNumber() {
        int num;
        String binStr = "", numStr;
        num = Integer.parseInt( IO.readln("Enter integer number : ") );
        numStr = ""+num;
        while (num > 0) {
            int digit = num % 2;
            binStr = digit + binStr;
            num = num / 2;
        }
        String output = "Integer Number : " + numStr + "\nBinnary number : " + binStr;
        IO.println(output);
    }

    static void main() {
        Example04_04.startMain();
    }
}


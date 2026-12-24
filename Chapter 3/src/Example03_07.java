import java.text.DecimalFormat;

public class Example03_07 {
    static void main(String[] args) {
        DecimalFormat twoDigit = new DecimalFormat("0.00");
        final int PER_LINE = 5;
        int sum = 0, count = 0;
        String result = " ";
        int first = Integer.parseInt(IO.readln("Enter first number : "));
        int second = Integer.parseInt(IO.readln("Enter second number : "));
        for (int num = first; num <= second; num++){
            sum += num;
            result += "\t" + num;
            if (++count % PER_LINE == 0) result += "\n";
        }
        result += "\nSummation of " + first + " to " + second + " = " + sum + "\n";
        result += "Average : " + twoDigit.format((float)sum/count);
        IO.println(result);
    }
}

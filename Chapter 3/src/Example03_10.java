import java.text.DecimalFormat;

public class Example03_10 {
    static void main(String[] args) {
        DecimalFormat twoDigit = new DecimalFormat("0.00");
        int MaxNum = Integer.parseInt(IO.readln("Enter number of data : "));
        double value, total = 0;
        for (int count = 1; count <= MaxNum; count++){
            value = Double.parseDouble(IO.readln("Enter float number # "+count +" : "));
            total += value;
        }
        double average = total / MaxNum;
        IO.println("Total value : "+ twoDigit.format(total));
        IO.println("Average value : " + twoDigit.format(average));
    }
}

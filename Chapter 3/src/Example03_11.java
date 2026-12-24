import java.text.DecimalFormat;

public class Example03_11 {
    static void main(String[] args) {
        DecimalFormat twoDigits = new DecimalFormat("0.00");
        int count = 0;
        double value = 0.0, total = 0.0;
        IO.println(">> Exit input enter -1 <<");
        while (value != -1.0){
            value =Double.parseDouble(IO.readln("Enter float number #" + (count+1) + " : "));
            if (value >= 0.00) {
                total += value;
                count++;
            }
        }
        double average = total / count;
        IO.println("Total value : " + twoDigits.format(total));
        IO.println("Average value : " + twoDigits.format(average));

    }
}

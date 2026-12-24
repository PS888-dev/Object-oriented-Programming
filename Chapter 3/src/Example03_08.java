import java.text.DecimalFormat;
import java.text.NumberFormat;

public class Example03_08 {
    static void main(String[] args) {
        final  double RATE = 0.045;
        DecimalFormat twoDigit = new DecimalFormat("###,##0.00");
        NumberFormat fmt = NumberFormat.getPercentInstance();
        fmt.setMinimumFractionDigits(2);
        IO.println(": Program Calculate Deposit : ");
        double principal = Double.parseDouble(IO.readln("Enter principal : "));
        double amount = principal, interest;
        for (int year = 1; year <= 5; year++) {
            interest = amount * RATE;
            amount = amount + interest;
        }
        String message = " ";
        message = "Principal = "+ twoDigit.format(principal)+"\n";
        message += "Interest rate = " + fmt.format(RATE)+"\n";
        message += "Year = 5\n";
        message += "Amount of deposit = "+twoDigit.format(amount);
        IO.println(message);
    }
}

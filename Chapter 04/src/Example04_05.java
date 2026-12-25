import java.text.DecimalFormat;

public class Example04_05 {
    public void start() {
        double principle = Double.parseDouble( IO.readln("Enter principle : ") );
        int year = Integer.parseInt( IO.readln("Enter year : ") );
        double rate = Double.parseDouble( IO.readln("Enter interest rate(%) : "));
        IO.println( calAmount(principle, rate, year) );
    }

    public String calAmount(double principle, double rate, int year) {
        String result = "";
        double amount, interest;
        DecimalFormat two = new DecimalFormat("#,###,##0.00");
        result = "Principle : " + two.format(principle) ;
        result += ", Inteest Rate : " + two.format(rate) + "%";
        result += ", Year : " + year + "\n";
        amount = principle;
        rate = rate / 100.0;
        result += "===============================================\n";
        result += "| Year |  Principle |  Interest  |    Total   |\n";
        result += "===============================================\n";
        for(int n = 1 ; n <= year ; n++) {
            interest = amount * rate;
            result += String.format("|  %2d  | %10s |",n, two.format(amount) );
            result += String.format(" %10s |", two.format(interest) );
            amount = amount + interest;
            result += String.format(" %10s |\n",two.format(amount) );
        }
        result += "===============================================\n";
        return result;
    }

    public static void main(String[] args) {
        new Example04_05().start();
    }
}
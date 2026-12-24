public class Example03_01 {
    static void main(String[] args) {
        final double PAYRATE = 12.25;
        double hour, salary;
        String type = IO.readln("Enter type employee(salary/hourly) : ");
        if (type.equals("salary") || type.equals("hourly")){
            if (type.equals("hourly")) {
            String strHour = IO.readln("Enter hour worked : ");
            hour = Double.parseDouble(strHour);
            salary = hour * PAYRATE;
            }
            else{
                salary = 23000.00;
            }
            IO.println("Wage pay : " + salary);
        }
        IO.print("End Program.");
    }
}

public class Example02_12 {
    static void main(String[] args) {
        String hourStr, rateStr;
        int hour;
        float rate, wage;

        hourStr = IO.readln("Enter hour work : ");
        hour = Integer.parseInt(hourStr);
        rateStr = IO.readln("Enter hourly rate : ");
        rate = Float.parseFloat(rateStr);
        wage = (hour <= 40) ? (hour * rate) : ((40 * rate) +((hour - 40) * 1.5f * rate));
        IO.println("Employee get wage : " + wage);

    }
}

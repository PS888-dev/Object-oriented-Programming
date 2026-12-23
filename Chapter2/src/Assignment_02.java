//ID : 69-060216-1201-0
//Name : Possawee Jindaprasert
//Room : IT1RC
//Section : 03

public class Assignment_02 {
    static void main() {
        float num = Float.parseFloat(IO.readln("Enter floating number : "));

        int n = (int) (num * 1000 + 0.5f);

        IO.println("Decimal number #1 : " + n / 100 % 10);
        IO.println("Decimal number #2 : " + n / 10 % 10);
        IO.println("Decimal number #3 : " + n % 10);
    }
}

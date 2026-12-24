//ID : 69-060216-1201-0
//Name : Possawee Jindaprasert
//Room : IT1RC
//Section : 03

public class Assignment_01 {
    static void main() {
        int number = Integer.parseInt(IO.readln("Enter integer number : "));

        int digit1 = number / 100;
        int digit2 = number / 10 % 10;
        int digit3 = number % 10;

        int sum = digit1 + digit2 + digit3;

        IO.println("Summation of digit : " + digit1 + "+" + digit2 + "+" + digit3 + " = " + sum);
    }
}
public class Example03_09 {
    static void main(String[] args) {
        int number, sum = 0, num =5;
        do {
            number = Integer.parseInt(IO.readln("Enter a positive intergers : "));
            sum = sum + number;
            num = num - 1;
        } while (num > 0);
        System.out.println("Sum value is "+ sum);
    }
}
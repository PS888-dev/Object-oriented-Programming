public class Example03_02 {
    static void main(String[] args) {
        int num1,num2,num3,min=0;
        num1 = Integer.parseInt(IO.readln("Enter integer number 1 : "));
        num2 = Integer.parseInt(IO.readln("Enter integer number 2 : "));
        num3 = Integer.parseInt(IO.readln("Enter integer number 3 : "));
        if (num1 < num2)
            if (num1 < num3)
                min = num1;
            else
                min = num3;
            else if (num2 < num3)
                min = num2;
            else
                min = num3;
            IO.println("minimum value : "+ min);
    }
}

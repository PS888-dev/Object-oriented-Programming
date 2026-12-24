import java.text.DecimalFormat;

public class Example03_12 {
    static void main(String[] args) {
        DecimalFormat fourDigit = new DecimalFormat("0.0000");
        boolean done = true;
        String strMenu = "  Main Menu\n================\n";
        strMenu += "1. Area Rectagle\n2. Area Circle\n3. Exit\nEnter Choice : ";
        do {
            IO.print(strMenu);
            int choice = Integer.parseInt(IO.readln());
            if (choice == 1) {
                IO.print("Enter width : ");
                float width = Float.parseFloat(IO.readln());
                IO.print("Enter height : ");
                float height = Float.parseFloat(IO.readln());
                float area = width * height;
                IO.println("Area of Rectangle = " + fourDigit.format(area));
            } else if (choice == 2) {
                IO.print("Enter radius : ");
                float radius = Float.parseFloat(IO.readln());
                float area = (float) (Math.PI * radius * radius);
                IO.println("Area of Circle = " + fourDigit.format(area));
            }
        }
    }
}

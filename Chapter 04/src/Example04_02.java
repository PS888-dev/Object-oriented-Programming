public class Example04_02 {
    public void mainProgram(){
        boolean done = true;
        int radius;
        double area, circum;
        IO.println("Program Calculate Area...");
        do {
            radius = Integer.parseInt(IO.readln("\nEnter radius(-1 : exit) : "));
            if (radius != -1){
                String result = String.format("Radius : %d\n", radius);
                result += String.format("Area Circle = %.2f\n",calArea(radius));
                result += String.format("Circumference = %.2f\n",calCircumference(radius));
                IO.println(result);
            }
            else if (radius == -1){
                IO.println("now exit program.");
                done = false;
            }
        } while(done);
    }
    public  double calArea(double radius){
        double area = Math.PI * Math.pow(radius,2);
        return area;
    }

    public  double calCircumference(double radius) {
        double circum = 2 * Math.PI * radius;
        return circum;
    }

    public static void main() {
        Example04_02 circle = new Example04_02();
        circle.mainProgram();
    }
}

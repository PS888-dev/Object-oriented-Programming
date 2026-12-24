public class Example02_10 {
    final double PI =3.1416;
    double area;

    public Example02_10(double radius) {
        area = PI * radius * radius;
    }
    public Example02_10(double width, double height){
        area = width * height;
    }
    public static void main(String[] args) {
        Example02_10 circle = new Example02_10(  10.0);
        IO.print("Calculate Area Circle  = "+ circle.area);
        Example02_10 rectangle = new Example02_10(  12.0,  20.0);
        IO.print("Calculate Area Rectangle = " + rectangle.area);
    }
}

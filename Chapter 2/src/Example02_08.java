public class Example02_08 {
    static void main(String[] args) {
        boolean result = false;
        int number = 5;
//        String corlor ="red";
        String corlor = new String("red"); //instance var or object
        IO.println("When number = " + number +", color = "+ corlor);
//        result = (number < 10) && (corlor == "red");
        result = (number < 10) && (corlor.equals("red"));
        IO.println("result = (number < 10) && (color == \"red\") = "+ result);
        result = (number < 10) || (corlor == "red");
        IO.println("result = (number < 10) || (color == \"red\") = "+ result);
        result = !(number < 10);
        IO.println("result = !(number < 10) = " + result);
//        result =!(corlor == "red");
        result =!(corlor.equals("red"));
        IO.println("result = !(color == \"red\") = " + result);
    }
}

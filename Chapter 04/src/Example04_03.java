public class Example04_03 {
    public void  MainMethod(){
        int num1,num2;
        DataClass data = new DataClass();
        String output ="";
        num1 = Integer.parseInt(IO.readln("Enter value 1 : "));
        num2 = Integer.parseInt(IO.readln("Enter value 2 : "));
        data.num1 = num1;
        data.num2 = num2;
        output = "\nPass by value:\n";
        output += "before call method num1 = " + num1 +", num2 = "+ num2;
        changeValue(num1,num2);
        output += "\nAfter call method num1 = " + num1 +", num2 = "+ num2;
        output += "\n\nPass by referance:\n";
        output += "\nbefore call method data.num1 = " + data.num1 +", data.num2 = "+ data.num2;
        changevalueClass(data);
        output += "\nAtter call method data.num1 = " + data.num1 +", data.num2 = "+ data.num2;
        IO.println(output);

    }
    public void  changeValue(int n1 , int n2){
        int temp = n1; n1 =n2; n2 =temp;
    }
    public static void  changevalueClass(DataClass ob ){
        int temp = ob.num1;
        ob.num1 = ob.num2;
        ob.num2 = temp;
    }
    public static void main(String[] args) {
        new Example04_03().MainMethod();
    }
}
class DataClass{
    int num1, num2;
}

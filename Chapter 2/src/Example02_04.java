public class Example02_04 {
    int age = 20;
    public Example02_04() {
        IO.println("Create object from Class Information");
        IO.println("Id : 69-060216-1201-0");
        IO.println("Name : Possawee Jindaprasert");
        IO.println("Department : Information Technology");
        IO.println("Class : 1RC");
    }

    public static void main(String[] args){
        Example02_04 info = new Example02_04();
        IO.println(info.age);
    }
}

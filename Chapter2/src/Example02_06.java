public class Example02_06 {
    long id = 6906021612010L;
    String name = "Possawee";
    String surname = "Jindaprasert";
    int age = 19;

    static void main(String[] args) {
        String info;
        Example02_06 person = new Example02_06();
        info = "ID : " + person.id + "\n";
        info += "Data person : " + person.name + " " + person.surname;
        info += ", " + person.age + "year old.\n";
        info += "==================================================\n";
        person.name = "John";
        person.surname = "Smith";
        person.age =34;
        info += "ID : " + person.id + "\n";
        info += "New data person : " + person.name + " " + person.surname;
        info += ", " + person.age + " year old.\n";
        IO.println(info);
        IO.println(info);
        IO.println(info);
    }
}

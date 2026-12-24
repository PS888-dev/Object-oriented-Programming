public class Example03_04 {
    static void main(String[] args) {
        int datOfWeek;
        datOfWeek = Integer.parseInt(IO.readln("Enter day of week : "));
        String dayName;
        switch (datOfWeek){
            case 1: dayName = "Sunday";break;
            case 2: dayName = "Monday";break;
            case 3: dayName = "Tuesday";break;
            default:dayName = "unknow";
        }
        IO.println("Day of week : " + datOfWeek);
        IO.println("Day name :" + dayName);
    }
}

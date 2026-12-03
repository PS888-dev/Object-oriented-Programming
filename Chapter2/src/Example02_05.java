public class Example02_05 {
    static void main(String[] args) {
        byte varByte = (byte) 376; // casting
        short varShort = (short) 32800;
        int varInt = 2000000000;
        long varLong = 500000000000L;
        float varFloat = 120e10F + 234e10F;
        double varDouble = 120e10 + 234e10;
        char varChar = 'A';
        IO.println("Value byte " + varByte);
        IO.println("Value Short " + varShort);
        IO.println("Value int " + varInt);
        IO.println("Value long " + varLong);
        IO.println("Value float " + varFloat);
        IO.println("Value double " + varDouble);
        IO.print("Value char : " + varChar);
        IO.println(", value ascii : " + (byte) varChar);
        IO.print("Value ascii : " + 68);
        IO.println(", value char : " + (char) 68);
    }
}

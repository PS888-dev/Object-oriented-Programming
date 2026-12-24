import java.text.NumberFormat;

public class Example03_06 {
    static void main(String[] args) {
        final int  NUM_GAMES = 12;
        IO.print("Enter number of games won (0 to " + NUM_GAMES + ") : ");
        int won = Integer.parseInt(IO.readln());

        while (won < 0 || won > NUM_GAMES) {
            IO.print("Invalid input. Please reenter : ");
            won = Integer.parseInt(IO.readln());
        }
        float ration = (float) won/NUM_GAMES;
        NumberFormat fmt = NumberFormat.getPercentInstance();
        IO.println("\nWinning percentage : " + fmt.format(ration));
    }
}

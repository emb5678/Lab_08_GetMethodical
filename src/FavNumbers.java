import java.util.Scanner;
public class FavNumbers {
    public static void main (String[] args) {
        Scanner scanner = new Scanner (System.in);

        int favoriteInt = SafeInput.getInt(scanner, "What's your favorite number?");
        System.out.println("You said your favorite number is " + favoriteInt + "!");

        double favoriteDouble = SafeInput.getDouble(scanner, "What's your favorite double number?");
        System.out.println("You said your favorite double number is " + favoriteDouble + "!");
    }
}

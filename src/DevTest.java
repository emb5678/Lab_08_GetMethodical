import java.util.Scanner;

public class DevTest {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        String name = SafeInput.getNonZeroLenLength(scanner, "What's your name?");
        System.out.println("Hi, " + name + "!");

        int number = SafeInput.getInt(scanner, "What's your favorite number?");
        System.out.println("Your favorite number is " + number + "!");

        double doubleValue = SafeInput.getDouble(scanner, "What's your double value?");
        System.out.println("You entered the double value " + doubleValue + "!");

        int age = SafeInput.getRangedInt(scanner, "What's your age?", 13, 19);
        System.out.println("You are " + age + " years old!");

        double rangedDouble = SafeInput.getRangedDouble(scanner, "Choose a number between 1 and 10.", 1, 10);
        System.out.println("You chose the number " + rangedDouble + "!");

        boolean ynChoice = SafeInput.getYNConfirm(scanner, "Do you like the letter Y or N more?");

        if (ynChoice) {
            System.out.println("You chose the letter Y!");
        } else {
            System.out.println("You chose the letter N!");
        }

        String zipCode = SafeInput.getRegExString(scanner, "What's your zip code?", "\\d{5}");
        System.out.println("Your zip code is " + zipCode + "!");
    }
}

import java.util.Scanner;
public class Reggie {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        String ssn = SafeInput.getRegExString(scanner, "What's your SSN?", "^\\d{3}-\\d{2}-\\d{4}$");
        System.out.println("You told me your SSN is: " + ssn);

        //My personal M number is not 5 digits like how it's stated in the assignment; I have more than what's said.
        //I have 8 digits instead of 5.
        String mNumber = SafeInput.getRegExString(scanner, "What's your M number?", "^(M|m)\\d{8}$");
        System.out.println("Your M number is: " + mNumber);

        String menuChoice = SafeInput.getRegExString(scanner, "What's your menu choice? Open, Save, View, or Quit?", "^[OoSsVvQq]$");
        System.out.println("Your menu choice is: " + menuChoice);

        if (menuChoice.equalsIgnoreCase("C")) {
            System.exit(0);
        }
    }
}

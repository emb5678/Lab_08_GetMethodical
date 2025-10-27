import java.util.Scanner;
public class GetUserName {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        String userName = SafeInput.getNonZeroLenLength(scanner, "What's your name?");
        System.out.println("Hi " + userName + "!");
    }
}

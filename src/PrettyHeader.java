import java.util.Scanner;
public class PrettyHeader {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        System.out.println("What do you want the message to say?");
        String message = scanner.nextLine();
        SafeInput.prettyHeader(message);
    }
}

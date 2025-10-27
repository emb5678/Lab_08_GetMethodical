import java.util.Scanner;
public class CheckOut {
    public static void main (String[] args) {
        Scanner scanner = new Scanner(System.in);

        boolean anotherItem;
        double finalCost = 0.0;

        try {
            do {
               System.out.println("Welcome to the $10 store, where everything is under $10.");

                Thread.sleep(1000);

                double priceOfItem = SafeInput.getRangedDouble(scanner, "What did you get?", 0.5, 10.00);
                finalCost += priceOfItem;

                Thread.sleep(1000);

                anotherItem = SafeInput.getYNConfirm(scanner, "Did you get anything else?");

                Thread.sleep(1000);

            }while(anotherItem);

            System.out.printf("Your final cost is: $%.2f%n", finalCost);
        } catch (Exception e) {
            throw new RuntimeException(e);
        }
    }
}

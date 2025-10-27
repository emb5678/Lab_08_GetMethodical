public class CtoFDisplay {
    public static void main(String [] args){
        System.out.printf("%-10s | %-10s%n", "Celsius", "Fahrenheit");
        System.out.println("---------------------------");

        for (int c = -100; c <= 100; c++) {
            double f = SafeInput.CtoF(c);
            System.out.printf("%-10s | %-10s%n", c, f);
        }
    }
}

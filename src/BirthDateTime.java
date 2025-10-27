import java.util.Scanner;
public class BirthDateTime {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        int birthYear = SafeInput.getRangedInt(scanner, "What is your birth year?", 1950, 2015);
        int birthMonth = SafeInput.getRangedInt(scanner, "What is your birth month?", 1, 12);

        int daysInMonth;

        switch (birthMonth) {
            case 1:
            case 3:
            case 5:
            case 7:
            case 8:
            case 10:
            case 12:
                daysInMonth = 31;
                break;
            case 4:
            case 6:
            case 9:
            case 11:
                daysInMonth = 30;
                break;
            case 2:
                if (birthYear % 4 == 0 && birthYear % 100 != 0 ||  birthYear % 400 == 0) {
                    daysInMonth = 29;
                } else {
                    daysInMonth = 28;
                }
            default:
                daysInMonth = 31;
        }

        int day = SafeInput.getRangedInt(scanner, "What day were you born on?", 1, daysInMonth);
        int hour = SafeInput.getRangedInt(scanner, "What hour were you born on?", 1, 24);
        int minute = SafeInput.getRangedInt(scanner, "What minute were you born on?", 1, 59);

        System.out.printf("You were born on %02d/%02d/%d at %02d:%02d%n", birthMonth, day, birthYear, hour, minute);
    }
}

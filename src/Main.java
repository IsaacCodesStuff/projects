import java.util.InputMismatchException;
import java.util.Scanner;

public class Main {
    public static void main (String[] args) {

        // Program initialization
        Scanner scanner = new Scanner (System.in);
        System.out.println();
        System.out.println("***************************************");
        System.out.println("* Welcome to ICS's Zodiac Identifier! *");
        System.out.println("***************************************");
        System.out.println();
        System.out.println("---------------------------------------");
        System.out.println("           Birth Information");
        System.out.println("---------------------------------------");

        // Mega loop for program
        boolean repeat;
        do {
            int month = getMonth(scanner);
            int day = getDay(scanner, month);

            System.out.println();
            System.out.println("---------------------------------------");
            System.out.println("              Your Sign");
            System.out.println("---------------------------------------");

            zodiacSign(month, day);

            System.out.println("---------------------------------------");

            repeat = repeatProgram(scanner);

            
        } while (repeat);

        System.out.println();
        System.out.println("---------------------------------------");
        System.out.println("Thank you for using Zodiac Identifier!");
        System.out.println("              Goodbye!");
        System.out.println("---------------------------------------");
        scanner.close();
    }

    public static int getMonth(Scanner scanner) {
        // Month input & validation logic
        int month = 0;
        do {
            try {
                System.out.print("Please enter your birth month: ");
                month = scanner.nextInt();

                if (month < 1 || month > 12) {
                    System.out.println("Invalid month! Please try again.");
                }
            } catch (InputMismatchException monthInputError) {
                System.out.println("Invalid input! Please enter a number.");
                scanner.nextLine();
                month = 0;
            }
        } while (month < 1 || month > 12);
        return month;
    }

    public static int getDay(Scanner scanner, int month) {
        // Day input & validation logic
        int day = 0;
        int maxDay = dayValidation(month);
        do {
            try {
                System.out.print("Please enter your birth day: ");
                day = scanner.nextInt();

                if (day < 1 || day > maxDay) {
                    System.out.println("Invalid day! Please try again.");
                }
            } catch (InputMismatchException dayInputError) {
                System.out.println("Invalid input! Please enter a number.");
                scanner.nextLine();
                day = 0;
            }
        } while (day < 1 || day > maxDay);

        return day;
    }

    public static int dayValidation(int month) {
        // Month/Day validation logic
        int maxDay = 0;
        switch (month) {
            case 2:
                maxDay = 28;
                break;

            case 4:
            case 6:
            case 9:
            case 11:
                maxDay = 30;
                break;

            default:
                maxDay = 31;
                break;
        }

        return maxDay;
    }

    public static void zodiacSign(int month, int day) {
        // Zodiac sign validation logic
        String signs[] = {
            "Aquarius",
            "Pisces",
            "Aries",
            "Taurus",
            "Gemini",
            "Cancer",
            "Leo",
            "Virgo",
            "Libra",
            "Scorpius",
            "Sagittarius",
            "Capricornus",
        };
        if ((month == 1 && day >= 20) || (month == 2 && day <= 18)) {
            System.out.println("          You're an " + signs[0] + "!");
        } else if ((month == 2 && day >= 19) || (month == 3 && day <= 20)) {
            System.out.println("          You're a " + signs[1] + "!");
        } else if ((month == 3 && day >= 21) || (month == 4 && day <= 19)) {
            System.out.println("          You're an " + signs[2] + "!");
        } else if ((month == 4 && day >= 20) || (month == 5 && day <= 20)) {
            System.out.println("          You're a " + signs[3] + "!");
        } else if ((month == 5 && day >= 21) || (month == 6 && day <= 21)) {
            System.out.println("          You're a " + signs[4] + "!");
        } else if ((month == 6 && day >= 22) || (month == 7 && day <= 22)) {
            System.out.println("          You're a " + signs[5] + "!");
        } else if ((month == 7 && day >= 23) || (month == 8 && day <= 22)) {
            System.out.println("          You're a " + signs[6] + "!");
        } else if ((month == 8 && day >= 23) || (month == 9 && day <= 22)) {
            System.out.println("          You're a " + signs[7] + "!");
        } else if ((month == 9 && day >= 23) || (month == 10 && day <= 23)) {
            System.out.println("          You're a " + signs[8] + "!");
        } else if ((month == 10 && day >= 24) || (month == 11 && day <= 21)) {
            System.out.println("          You're a " + signs[9] + "!");
        } else if ((month == 11 && day >= 22) || (month == 12 && day <= 21)) {
            System.out.println("         You're a " + signs[10] + "!");
        } else if ((month == 12 && day >= 22) || (month == 1 && day <= 19)) {
            System.out.println("         You're a " + signs[11] + "!");
        } else {
            System.out.println("    What's your sign? The Singularity?");
        }
    }

    public static boolean repeatProgram(Scanner scanner) {
        char choice;
        
        System.out.println();
        System.out.println("---------------------------------------");
        System.out.println("             Program Menu");
        System.out.println("---------------------------------------");
        do {
            // Choice to repeat program
            System.out.print("Would you like to try again? [y/N]: ");

            choice = Character.toLowerCase(scanner.next().charAt(0));

            if (choice != 'y' && choice != 'n') {
                System.out.println("You had TWO choices, and you chose something else?!");
            }
        } while (choice != 'y' && choice != 'n');

        return choice == 'y';
    }
}
import java.util.Scanner;

public class practical1 {
    public static void main(String args[]) {
        // Q1();
        // Q2();
        Q3();
    }

    public static void Q1() {
        Scanner scanner = new Scanner(System.in);

        System.out.print("Enter name: ");
        String name = scanner.nextLine();
        System.out.println();

        System.out.print("How many subjects you have in this semester: ");
        int subjects = scanner.nextInt();
        scanner.nextLine();
        System.out.println();

        System.out.print("What is the programme that you're currently studying?: ");
        String programme = scanner.nextLine();
        System.out.println();

        System.out.println("Welcome " + name + " from " + programme + "!");
        System.out.println("Good luck in all " + subjects + " courses you have in this semester!");

        scanner.close();
    }

    public static void Q2() {
        Scanner scanner = new Scanner(System.in);

        final int km_to_m = 1000;
        final int m_to_cm = 100;
        final int cm_to_mm = 10;

        System.out.println("---------------Configuration: <Default>----------------");
        System.out.print("Enter the distance (kilometers):");
        int distance = scanner.nextInt();

        System.out.printf("Distance in meters: %d kilometers\n", distance * km_to_m);
        System.out.printf("Distance in centimeters: %d meters\n", distance * km_to_m * m_to_cm);
        System.out.printf("Distance in millimeters: %d millimeters\n", distance * km_to_m * m_to_cm * cm_to_mm);

        scanner.close();
    }

    public static void Q3() {
        Scanner scanner = new Scanner(System.in);

        System.out.print("Enter 8 digit credit card number: ");
        int cardNumber;
        cardNumber = scanner.nextInt();

        int sum1 = 0;
        int temp1 = cardNumber;

        for (int i = 1; i < 8; i += 2) {
            sum1 += temp1 % 10;
            temp1 /= 100; // move left two digits, base ten
        }

        int sum2 = 0;
        int temp2 = cardNumber / 10;

        for (int i = 1; i < 8; i += 2) {
            int digit = (temp2 % 10) * 2;
            sum2 += digit % 10;
            digit /= 10;
            sum2 += digit % 100;
            temp2 /= 100;
        }

        int finalSum = sum1 + sum2;

        if (finalSum % 10 == 0)
            System.out.println("The credit card number is valid.");
        else {
            System.out.println("The credit card number is not valid.");
            System.out.println("The last digit should be " + ((cardNumber - finalSum + 10) % 10));
        }
        scanner.close();
    }
}

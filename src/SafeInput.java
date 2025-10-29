import java.util.Scanner;
import java.util.regex.Pattern;


public class SafeInput {

    public static String getNonZeroLenString(Scanner pipe, String prompt) {
        String retString;
        do {
            System.out.print("\n" + prompt + ": "); // show prompt and add space
            retString = pipe.nextLine();
        } while (retString.isEmpty());
        return retString;
    }

    public static int getInt(Scanner pipe, String prompt) {
        int value = 0;
        boolean done = false;

        do {
            System.out.print("\n" + prompt + ": ");
            if (pipe.hasNextInt()) {
                value = pipe.nextInt();
                pipe.nextLine();
                done = true;
            } else {
                System.out.println("Invalid input. Please enter an int.");
                pipe.nextLine();
            }
        } while (!done);

        return value;
    }

    public static double getDouble(Scanner pipe, String prompt) {
        double value = 0;
        boolean done = false;

        do {
            System.out.println("\n" + prompt + ": ");
            if (pipe.hasNextDouble()) {
                value = pipe.nextDouble();
                pipe.nextLine();
                done = true;
            } else {
                System.out.println("Invalid input. Please enter a double.");
                pipe.nextLine();
            }
        } while (!done);
        return value;
    }

    public static int getRangedInt(Scanner pipe, String prompt, int low, int high) {
        int value = 0;
        boolean done = false;

        do {
            System.out.println("\n" + prompt + " [" + low + " - " + high + "]: ");
            if (pipe.hasNextInt()) {
                value = pipe.nextInt();
                pipe.nextLine();

                if (value >= low && value <= high) {
                    done = true;
                } else {
                    System.out.println("Invalid input. Int must be between " + low + " and " + high);
                }
            } else {
                System.out.println("Invalid input. Must enter an int.");
                pipe.nextLine();
            }
        } while (!done);
        return value;
    }

    public static double getRangedDouble(Scanner pipe, String prompt, double low, double high) {
        double value = 0;
        boolean done = false;

        do {
            System.out.println("\n" + prompt + " [" + low + " - " + high + "]: ");
            if (pipe.hasNextDouble()) {
                value = pipe.nextDouble();
                pipe.nextLine();

                if (value >= low && value <= high) {
                    done = true;
                } else {
                    System.out.println("Invalid input. Double must be between " + low + " and " + high);
                }
            } else {
                System.out.println("Invalid input. Must enter a double.");
                pipe.nextLine();
            }
        } while (!done);
        return value;
    }

    public static boolean getYNConfirm(Scanner pipe, String prompt) {
        String response;
        boolean valid = false;
        boolean result = false;

        do {
            System.out.println("\n" + prompt + " [Y/N]: ");
            response = pipe.nextLine();

            if (response.equalsIgnoreCase("Y")) {
                result = true;
                valid = true;
            } else if (response.equalsIgnoreCase("N")) {
                result = false;
                valid = true;
            } else {
                System.out.println("Invalid input. Please enter Y or N.");
            }
        } while (!valid);
        return result;
    }

    public static String getRegExString(Scanner pipe, String prompt, String regEx) {
        String input;
        boolean valid = false;

        do {
            System.out.println("\n" + prompt + ": ");
            input = pipe.nextLine();

            if (input.matches(regEx)) {
                valid = true;
            } else {
                System.out.println("Invalid input. Please enter your zip code: ");
            }
        } while (!valid);
        return input;
    }

    public static void prettyHeader(String msg) {
        final int WIDTH = 60;


        for (int i = 0; i < WIDTH; i++) {
            System.out.print("*");
        }
        System.out.println();


        int msgLength = msg.length();
        int innerWidth = WIDTH - 6;
        int spaces = innerWidth - msgLength;
        int leftSpaces = spaces / 2;
        int rightSpaces = spaces - leftSpaces;


        System.out.print("***");
        for (int i = 0; i < leftSpaces; i++) {
            System.out.print(" ");
        }
        System.out.print(msg);
        for (int i = 0; i < rightSpaces; i++) {
            System.out.print(" ");
        }
        System.out.println("***");


        for (int i = 0; i < WIDTH; i++) {
            System.out.print("*");
        }
        System.out.println();
    }

    public static int favInt(Scanner pipe, String prompt) {
        int value = 0;
        boolean done = false;

        do {
            System.out.print("\n" + prompt + ": ");
            if (pipe.hasNextInt()) {
                value = pipe.nextInt();
                pipe.nextLine();
                done = true;
            } else {
                System.out.println("Invalid input. Please enter an int.");
                pipe.nextLine();
            }
        } while (!done);

        return value;
    }

    public static double favDouble(Scanner pipe, String prompt) {
        double value = 0;
        boolean done = false;

        do {
            System.out.print("\n" + prompt + ": ");
            if (pipe.hasNextDouble()) {
                value = pipe.nextDouble();
                pipe.nextLine();
                done = true;
            } else {
                System.out.println("Invalid input. Please enter an int.");
                pipe.nextLine();
            }
        } while (!done);

        return value;
    }

    public static int rangedIntBDT(Scanner pipe, String prompt, int min, int max) {
        int value = 0;
        boolean done = false;

        do {
            System.out.println("\n" + prompt + " [" + min + " - " + max + "]: ");
            if (pipe.hasNextInt()) {
                value = pipe.nextInt();
                pipe.nextLine();

                if (value >= min && value <= max) {
                    done = true;
                } else {
                    System.out.println("Invalid input. Int must be between " + min + " and " + max);
                }
            } else {
                System.out.println("Invalid input. Must enter an int.");
                pipe.nextLine();
            }
        } while (!done);
        return value;
    }

    public static double getRangedDoubleCheckout(Scanner pipe, String prompt, double low, double high) {
        double value = 0;
        boolean done = false;

        do {
            System.out.println("\n" + prompt + " [" + low + " - " + high + "]: ");
            if (pipe.hasNextDouble()) {
                value = pipe.nextDouble();
                pipe.nextLine();

                if (value >= low && value <= high) {
                    done = true;
                } else {
                    System.out.println("Invalid input. Double must be between " + low + " and " + high);
                }
            } else {
                System.out.println("Invalid input. Must enter a double.");
                pipe.nextLine();
            }
        } while (!done);
        return value;
    }

    public static boolean getYNConfirmCheckout(Scanner pipe, String prompt) {
        String response;
        boolean valid = false;
        boolean result = false;

        do {
            System.out.println("\n" + prompt + " [Y/N]: ");
            response = pipe.nextLine();

            if (response.equalsIgnoreCase("Y")) {
                result = true;
                valid = true;
            } else if (response.equalsIgnoreCase("N")) {
                result = false;
                valid = true;
            } else {
                System.out.println("Invalid input. Please enter Y or N.");
            }
        } while (!valid);
        return result;
    }

    public static void checkout(Scanner in) {
        double total = 0;
        boolean moreItems;

        System.out.println("Welcome to the $10 Store!");

        do {
            double price = getRangedDoubleCheckout(in, "Enter the price of your item", 0.50, 10.00);
            total += price;

            moreItems = getYNConfirmCheckout(in, "Do you have any more items?");
        } while (moreItems);

        System.out.printf("\nYour total is: $%.2f\n", total);
    }

    public static String getRegExstring(Scanner in, String prompt, String regExPattern) {
        String input;
        boolean done = false;

        do {
            System.out.println("\n" + prompt + ": ");
            input = in.nextLine();
            if (Pattern.matches(regExPattern, input)) {
                done = true;
            } else {
                System.out.println("Invalid input. You must match the pattern: " + regExPattern);
            }
        } while (!done);
        return input;
    }

    public static double CtoF(double celsius) {
        return (celsius * 9.0 / 5.0) + 32.0;
    }
}





import java.util.Scanner;

public class Validate {

    private final static Scanner in = new Scanner(System.in);
    
    // Regex for base systems
    private static final String BINARY_VALID = "[0-1]+";
    private static final String DECIMAL_VALID = "[0-9]+";
    private static final String HEXADECIMAL_VALID = "[0-9A-Fa-f]+";

    public static int checkInputIntLimit(int min, int max) {
        while (true) {
            try {
                int result = Integer.parseInt(in.nextLine().trim());
                if (result < min || result > max) {
                    throw new NumberFormatException();
                }
                return result;
            } catch (NumberFormatException e) {
                System.err.println("Please input number in range [" + min + ", " + max + "]");
                System.out.print("Enter again: ");
            }
        }
    }

    // Common input function for input values
    public static String checkInputInputValue(String msg, int base) {
        System.out.print(msg);
        String result;
        while (true) {
            result = in.nextLine().trim();
            if (base == 2 && result.matches(BINARY_VALID)) {
                return result;
            } else if (base == 10 && result.matches(DECIMAL_VALID)) {
                return result;
            } else if (base == 16 && result.matches(HEXADECIMAL_VALID)) {
                return result;
            }
            
            // Error message depending on base
            if (base == 2) System.err.println("Must be enter 0 or 1");
            else if (base == 10) System.err.println("Must be enter 0-9");
            else if (base == 16) System.err.println("Must be enter 0-9, A-F");
            
            System.out.print("Enter again: ");
        }
    }
}
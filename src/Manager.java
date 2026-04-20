public class Manager {

    // Display main menu
    public static int menu() {
        System.out.println("1. Convert From Binary.");
        System.out.println("2. Convert From Decimal.");
        System.out.println("3. Convert From Hexa.");
        System.out.println("4. Exit");
        System.out.print("Enter your choice: ");
        return Validate.checkInputIntLimit(1, 4);
    }

    // Display submenu to select target base system
    public static int displayConvert(String from, String toCase1, String toCase2) {
        System.out.println("1. Convert from " + from + " to " + toCase1);
        System.out.println("2. Convert from " + from + " to " + toCase2);
        System.out.print("Enter your choice: ");
        return Validate.checkInputIntLimit(1, 2);
    }

    // General processing: Create a Number object and call the convert function of that object
    public static void processConvert(int inputBase, String inputBaseStr, 
                                      int outputBase1, String outputBaseStr1, 
                                      int outputBase2, String outputBaseStr2) {
        
        // Enter input value
        String value = Validate.checkInputInputValue("Enter number " + inputBaseStr + ": ", inputBase);
        
        // Create Number object (According to OOP design on the board)
        Number currentNumber = new Number(inputBase, value);

        // Select the base system you want to convert to
        int choice = displayConvert(inputBaseStr, outputBaseStr1, outputBaseStr2);
        
        int targetBase;
        String targetBaseStr;
        
        // Determine targetBase based on selection
        if (choice == 1) {
            targetBase = outputBase1;
            targetBaseStr = outputBaseStr1;
        } else {
            targetBase = outputBase2;
            targetBaseStr = outputBaseStr2;
        }

        // Call the convert method of the Number class
        Number resultNumber = currentNumber.convert(targetBase);

        // Print the result
        System.out.println(targetBaseStr.substring(0, 1).toUpperCase() + targetBaseStr.substring(1) + ": " 
                + resultNumber.getValue());
    }

    // Functions called from Main, passing parameters to common processing functions
    public static void convertFromBinary() {
        processConvert(2, "binary", 10, "decimal", 16, "hexadecimal");
    }

    public static void convertFromDecimal() {
        processConvert(10, "decimal", 2, "binary", 16, "hexadecimal");
    }

    public static void convertFromHexa() {
        processConvert(16, "hexadecimal", 2, "binary", 10, "decimal");
    }
}
public class Main {

    public static void main(String[] args) {
        // Loop until user wants to exit
        while (true) {
            int choice = Manager.menu();
            switch (choice) {
                case 1:
                    Manager.convertFromBinary();
                    break;
                case 2:
                    Manager.convertFromDecimal();
                    break;
                case 3:
                    Manager.convertFromHexa();
                    break;
                case 4:
                    return;
            }
            System.out.println(); // Dòng trống cho dễ nhìn
        }
    }
}
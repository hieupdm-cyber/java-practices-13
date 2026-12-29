import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        int choice;

        do {
            printMenu();
            choice = readInt(scanner, "Enter your choice: ");

            switch (choice) {
                case 1: {
                    int height = readPositiveInt(scanner, "Enter height (rows): ");
                    int width = readPositiveInt(scanner, "Enter width (columns): ");
                    printRectangle(height, width);
                    break;
                }
                case 2: {
                    int size = readPositiveInt(scanner, "Enter size: ");
                    printBottomLeftTriangle(size);
                    break;
                }
                case 3: {
                    int size = readPositiveInt(scanner, "Enter size: ");
                    printTopLeftTriangle(size);
                    break;
                }
                case 4: {
                    int size = readPositiveInt(scanner, "Enter size: ");
                    printTopRightTriangle(size);
                    break;
                }
                case 5: {
                    int size = readPositiveInt(scanner, "Enter size: ");
                    printBottomRightTriangle(size);
                    break;
                }
                case 6: {
                    int height = readPositiveInt(scanner, "Enter height: ");
                    printIsoscelesTriangle(height);
                    break;
                }
                case 0:
                    System.out.println("Goodbye!");
                    break;
                default:
                    System.out.println("Invalid choice. Please try again.");
                    break;
            }
            System.out.println();
        } while (choice != 0);

        scanner.close();
    }

    private static void printMenu() {
        System.out.println("=== Menu ===");
        System.out.println("1. Print the rectangle");
        System.out.println("2. Print the square triangle (bottom-left)");
        System.out.println("3. Print the square triangle (top-left)");
        System.out.println("4. Print the square triangle (top-right)");
        System.out.println("5. Print the square triangle (bottom-right)");
        System.out.println("6. Print the isosceles triangle");
        System.out.println("0. Exit");
    }

    private static int readInt(Scanner scanner, String prompt) {
        while (true) {
            System.out.print(prompt);
            if (scanner.hasNextInt()) {
                return scanner.nextInt();
            }
            System.out.println("Invalid input. Please enter an integer.");
            scanner.next();
        }
    }

    private static int readPositiveInt(Scanner scanner, String prompt) {
        while (true) {
            int value = readInt(scanner, prompt);
            if (value > 0) {
                return value;
            }
            System.out.println("Please enter a positive integer.");
        }
    }

    private static void printRectangle(int height, int width) {
        for (int i = 0; i < height; i++) {
            for (int j = 0; j < width; j++) {
                System.out.print(" * ");
            }
            System.out.println();
        }
    }

    private static void printBottomLeftTriangle(int size) {
        for (int i = 1; i <= size; i++) {
            for (int j = 0; j < i; j++) {
                System.out.print(" * ");
            }
            System.out.println();
        }
    }

    private static void printTopLeftTriangle(int size) {
        for (int i = size; i >= 1; i--) {
            for (int j = 0; j < i; j++) {
                System.out.print(" * ");
            }
            System.out.println();
        }
    }

    private static void printTopRightTriangle(int size) {
        for (int i = 0; i < size; i++) {
            for (int j = 0; j < i; j++) {
                System.out.print("   ");
            }
            for (int j = 0; j < size - i; j++) {
                System.out.print(" * ");
            }
            System.out.println();
        }
    }

    private static void printBottomRightTriangle(int size) {
        for (int i = 1; i <= size; i++) {
            for (int j = 0; j < size - i; j++) {
                System.out.print("   ");
            }
            for (int j = 0; j < i; j++) {
                System.out.print(" * ");
            }
            System.out.println();
        }
    }

    private static void printIsoscelesTriangle(int height) {
        for (int i = 0; i < height; i++) {
            for (int j = 0; j < height - 1 - i; j++) {
                System.out.print(" ");
            }
            for (int j = 0; j < 2 * i + 1; j++) {
                System.out.print("*");
            }
            System.out.println();
        }
    }
}

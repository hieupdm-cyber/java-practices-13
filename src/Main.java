public class Main {
    public static void main(String[] args) {
        // Print the rectangle 3x6
        for (int i = 0; i < 3; i++) {
            for (int j = 0; j < 6; j++) {
                System.out.print(" * ");
            }
            System.out.println();
        }

        // Print the square triangle
        for (int i = 0; i < 6; i++) {
            for (int j = 0; j < i; j++) {
                System.out.print(" * ");
            }
            System.out.println();
        }

        for (int i = 0; i < 6; i++) {
            for (int j = 0; j < i; j++) {
                System.out.print("   ");
            }
            for (int j = 0; j < 5 - i; j++) {
                System.out.print(" * ");
            }
            System.out.println();
        }

        for (int i = 6; i > 0; i--) {
            for (int j = 0; j < i; j++) {
                System.out.print(" * ");
            }
            System.out.println();
        }

        for (int i = 6; i > 0; i--) {
            for (int j = 0; j < i; j++) {
                System.out.print("   ");
            }
            for (int j = 0; j < 6 - i; j++) {
                System.out.print(" * ");
            }
            System.out.println();
        }

        // Print the isosceles triangle
        for (int i = 0; i < 5; i++) {
            for (int j = 0; j < 5 - i; j++) {
                System.out.print(" ");
            }
            for (int j = 0; j < 2 * i + 1; j++) {
                System.out.print("*");
            }
            System.out.println();
        }
    }
}

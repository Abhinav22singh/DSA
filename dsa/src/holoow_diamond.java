public class holoow_diamond {
    public static void main(String[] args) {

        int n = 5;


        for (int row = 1; row <= n; row++) {

            for (int space = 1; space <= n - row; space++) {
                System.out.print("  ");
            }

            if (row == 1) {
                System.out.print("*");
            } else {
                System.out.print("* ");

                for (int col = 1; col <= (2 * row - 3); col++) {
                    System.out.print("  ");
                }

                System.out.print("*");
            }

            System.out.println();
        }


        for (int row = n - 1; row >= 1; row--) {

            for (int space = 1; space <= n - row; space++) {
                System.out.print("  ");
            }

            if (row == 1) {
                System.out.print("*");
            } else {
                System.out.print("* ");

                for (int col = 1; col <= (2 * row - 3); col++) {
                    System.out.print("  ");
                }

                System.out.print("*");
            }

            System.out.println();
        }
    }
}
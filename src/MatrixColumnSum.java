import java.util.Scanner;

public class MatrixColumnSum {
    public static void main(String[] args) {

        Scanner scanner = new Scanner(System.in);

        int rows = 3;
        int cols = 2;
        int[][] A = new int[rows][cols];

        // Input
        for (int i = 0; i < rows; i++) {
            for (int j = 0; j < cols; j++) {
                System.out.print("A[" + i + "][" + j + "] = ");
                if (scanner.hasNextInt()) {
                    A[i][j] = scanner.nextInt();
                } else {
                    System.out.println("Введіть ціле число");
                    scanner.next();
                    j--;
                }
            }
        }

        // Output
        System.out.println("\nМатриця A:");
        for (int i = 0; i < rows; i++) {
            for (int j = 0; j < cols; j++) {
                System.out.print(A[i][j] + "\t");
            }
            System.out.println();
        }

        // Sum
        int[] columnSums = new int[cols];

        for (int j = 0; j < cols; j++) {
            for (int i = 0; i < rows; i++) {
                columnSums[j] += A[i][j];
            }
        }

        // Output sum
        for (int j = 0; j < cols; j++) {
            System.out.println("Сума стовпеця " + (j + 1) + ": " + columnSums[j]);
        }

        scanner.close();
    }
}

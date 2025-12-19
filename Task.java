import java.util.Random;
import java.util.Scanner;

public class Task {

    static Scanner sc = new Scanner(System.in);
    static Random rand = new Random();

    public static void main(String[] args) {

        int p = getArraySize();
        int[][] grid = generateGrid(p);

        System.out.println("\nGenerated 2D array:");
        printGrid(grid, -1);

        int highlight = getHighlightNumber();

        System.out.println("\nArray with " + highlight + " highlighted:");
        int count = printGrid(grid, highlight);

        System.out.println("\nNumber " + highlight + " appeared " + count + " time(s)");
    }

    // ---------------- INPUT METHODS ----------------

    static int getArraySize() {
        while (true) {
            try {
                System.out.print("Enter array size (for PxP array): ");
                int n = Integer.parseInt(sc.nextLine());
                if (n > 0)
                    return n;
                else
                    System.out.println("Size must be positive.");
            } catch (Exception e) {
                System.out.println("Invalid input. Enter a number.");
            }
        }
    }

    static int getHighlightNumber() {
        while (true) {
            try {
                System.out.print("\nEnter a number to highlight (even number 2-16): ");
                int n = Integer.parseInt(sc.nextLine());
                if (n >= 2 && n <= 16 && n % 2 == 0)
                    return n;
                else
                    System.out.println("Number must be EVEN and between 2 and 16.");
            } catch (Exception e) {
                System.out.println("Invalid input. Enter a valid even number.");
            }
        }
    }

    // ---------------- GRID METHODS ----------------

    static int[][] generateGrid(int p) {
        int[][] arr = new int[p][p];
        int[] evens = {2, 4, 6, 8, 10, 12, 14, 16};

        for (int i = 0; i < p; i++) {
            for (int j = 0; j < p; j++) {
                arr[i][j] = evens[rand.nextInt(evens.length)];
            }
        }
        return arr;
    }

    static int printGrid(int[][] grid, int highlight) {
        int p = grid.length;
        int count = 0;

        // Column headers
        System.out.print("    ");
        for (int i = 0; i < p; i++) {
            System.out.printf("%02d   ", i);
        }
        System.out.println();

        printLine(p);

        // Rows
        for (int i = 0; i < p; i++) {
            System.out.printf("%02d |", i);
            for (int j = 0; j < p; j++) {
                if (grid[i][j] == highlight) {
                    System.out.printf("[%2d]|", grid[i][j]);
                    count++;
                } else {
                    System.out.printf(" %2d |", grid[i][j]);
                }
            }
            System.out.println();
            printLine(p);
        }
        return count;
    }

    static void printLine(int p) {
        System.out.print("    +");
        for (int i = 0; i < p; i++) {
            System.out.print("----+");
        }
        System.out.println();
    }
}

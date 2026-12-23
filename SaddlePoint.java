// 3. Terrain Map Saddle-Point Lookout Spotter
// Scenario
// Hiker Arjun searches a 3-by-3 elevation grid ([[3,7,8],[9,11,13],[15,16,17]]) for a special saddle lookout—a point that is strictly the lowest elevation in its own row AND simultaneously the highest elevation in its own column.
// Check each row's minimum value and verify whether that exact cell is also the maximum in its column.
// 1. Dual Condition: Cell must be minimum in its row and maximum in its column.
// 2. Output: Print the value and 1-based row/column position.
// Problem Requirement
// Find the saddle point (row minimum and column maximum) inside a 3-by-3 elevation grid.
// Sample Input


// Grid: [[3, 7, 8], [9, 11, 13], [15, 16, 17]]
// Sample Output

// Saddle Point: 15 at (Row 3, Col 1)
  
package Day5;
import java.util.Scanner;

public class SaddlePoint {
    public static int findMinInRow(int[][] arr, int row, int n) {
        int min = arr[row][0];
        int colIndex = 0;
        for (int j = 1; j < n; j++) {
            if (arr[row][j] < min) {
                min = arr[row][j];
                colIndex = j;
            }
        }
        return colIndex;
    }
    public static void findSaddlePoint(int[][] arr, int n) {
        boolean found = false;
        for (int i = 0; i < n; i++) {
            int colIndex = findMinInRow(arr, i, n);
            int min = arr[i][colIndex];
            boolean isSaddle = true;
            for (int k = 0; k < n; k++) {
                if (arr[k][colIndex] > min) {
                    isSaddle = false;
                    break;
                }
            }
            if (isSaddle) {
                System.out.println("Saddle Point: " + min);
                System.out.println("Position: Row " + (i + 1) +", Col " + (colIndex + 1));
                found = true;
            }
        }
        if (!found) {
            System.out.println("No Saddle Point Found");
        }
    }
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int n = 3;
        int[][] arr = new int[n][n];
        System.out.println("Enter matrix elements:");
        for (int i = 0; i < n; i++) {
            for (int j = 0; j < n; j++) {
                arr[i][j] = sc.nextInt();
            }
        }
        findSaddlePoint(arr, n);
        sc.close();
    }
}


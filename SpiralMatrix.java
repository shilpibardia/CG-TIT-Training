// 1. Spiral Clockwise 3x3 Warehouse Shelf Walk
// Scenario
// Inside a 3-by-3 square shelf grid ([[1,2,3],[4,5,6],[7,8,9]]), inventory drone Zippy inspects every bin strictly along a clockwise inward spiral—top row left-to-right, right column top-to-bottom, bottom row right-to-left, left column bottom-to-top, then the center cell.
// Track top, bottom, left, and right boundaries narrowing inward until every cell has been visited once.
// 1. Boundary Shrink: Sweep top row (top++), right col (right--), bottom row (bottom--), left col (left++).
// 2. Output: Print all 9 visited bin numbers in spiral order.
// Problem Requirement
// Visit and print every cell of a 3-by-3 grid in clockwise inward spiral order.
// Sample Input

// 3x3 Grid: [[1, 2, 3], [4, 5, 6], [7, 8, 9]]
// Sample Output

// Spiral Order: [1, 2, 3, 6, 9, 8, 7, 4, 5]

package Day5;
import java.util.ArrayList;
import java.util.Scanner;
public class SpiralMatrix {
    public static void main(String[] agrs){
        int [][] matrix={
            {1, 2, 3},
            {4, 5, 6},
            {7, 8, 9}
        };
        int top = 0;
        int bottom = matrix.length - 1;
        int left = 0;
        int right = matrix[0].length - 1;

        ArrayList<Integer> result = new ArrayList<>();

        while (top <= bottom && left <= right) {

            for (int i = left; i <= right; i++) {
                result.add(matrix[top][i]);
            }
            top++;
            for (int i = top; i <= bottom; i++) {
                result.add(matrix[i][right]);
            }
            right--;
            if (top <= bottom) {
                for (int i = right; i >= left; i--) {
                    result.add(matrix[bottom][i]);
                }
                bottom--;
            }
            if (left <= right) {
                for (int i = bottom; i >= top; i--) {
                    result.add(matrix[i][left]);
                }
                left++;
            }
        }
        System.out.println("Spiral Order: " + result);

    }
}


// public class A16_L2_SpiralShelfWalk {     
//     public static void main(String[] args) {         
//         int[][] g = { {1,2,3}, {4,5,6}, {7,8,9} }; 
//         int top = 0, bot = 2, left = 0, right = 2, cnt = 0;         
//         System.out.print("Spiral Order: [");         
//         while (top <= bot && left <= right) {             
//             for (int c = left; c <= right; c++) 
//                 System.out.print((cnt++ > 0 ? ", " : "") + g[top][c]); 
//             top++;             
//             for (int r = top; r <= bot; r++) System.out.print(", " + g[r][right]); 
//             right--;             
//             if (top <= bot) { 
//                 for (int c = right; c >= left; c--) System.out.print(", " + g[bot][c]);
//                 bot--;
//             }             
//             if (left <= right) { 
//                 for (int r = bot; r >= top; r--) 
//                     System.out.print(", " + g[r][left]); left++; 
//                 }         
//             }         
//             System.out.println("]");     } }

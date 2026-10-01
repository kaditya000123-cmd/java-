public class SearchIn2DSortedArray {
    public static boolean searchmatrix(int matrix[][], int target) {
        int n = matrix.length;
        int m = matrix[0].length;

        int row = 0;
        int col = m - 1;

        while (row < n && col >= 0) {
            if (matrix[row][col] < target) {
                row++;
            } else if (matrix[row][col] > target) {
                col--;
            } else {
                return true;
            }
        }
        return false;
    }

    public static void main(String[] args) {
        int matrix[][] = {
            {3, 5, 11, 13, 20},
            {6, 7, 12, 15, 21},
            {8, 9, 14, 18, 23},
            {19, 24, 28, 30, 35}
        };

        System.out.println(searchmatrix(matrix, 9));
    }
}
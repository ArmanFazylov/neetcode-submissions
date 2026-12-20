// time: O(log m*n), space: O(1)
class Solution {
    public boolean searchMatrix(int[][] matrix, int target) {
        int rows = matrix.length;
        int cols = matrix[0].length;

        int l = 0;
        int r = rows * cols - 1;

        while (l <= r) {
            int mid = l + (r - l) / 2;
            int row = mid / cols;
            int col = mid % cols;

            if (target == matrix[row][col]) 
                return true;
            else if (target > matrix[row][col]) 
                l = mid + 1;
            else 
                r = mid - 1;
        }

        return false;
    }

   
}

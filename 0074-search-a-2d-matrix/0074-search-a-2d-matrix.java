class Solution {
    public boolean searchMatrix(int[][] mat, int target) {
        int m = mat.length;
        int n = mat[0].length;

        int i = 0 , j = m-1;

        while(i<=j){
            int mid = (j-i)/2+i;

            if(mat[mid][0] <= target &&  target <= mat[mid][n-1] ) break;
            else if(mat[mid][0] > target) j = mid-1;
            else i = mid+1;

        }
        if(i > j) return false;

        int row = (j-i)/2+i;

        int l = 0 , r= n-1;

        while(l <=r){
            int mid = (r-l)/2 + l;

            if(mat[row][mid] == target) return true;
            else if(mat[row][mid] > target) r = mid-1;
            else l = mid+1;
        }
        return false;
    }
}
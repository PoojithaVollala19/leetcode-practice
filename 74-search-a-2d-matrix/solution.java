// 0 ms | 43.7 MB
class Solution {
    public boolean searchMatrix(int[][] matrix, int target) {
        int top=0,bottom=matrix.length-1;
        while(top<=bottom)
        {
            int mid1=top+(bottom-top)/2;
            int l=0,r=matrix[0].length-1;
            if(target>=matrix[mid1][0]&&target<=matrix[mid1][matrix[0].length-1])
            {
            while(l<=r)
            {
                int mid2=l+(r-l)/2;
                if(matrix[mid1][mid2]==target)
                return true;
                else if(target>matrix[mid1][mid2])
                l=mid2+1;
                else
                r=mid2-1;
            }
            return false;
            }
            else if(target>matrix[mid1][matrix[0].length-1])
            top=mid1+1;
            else
            bottom=mid1-1;

            
        }
        return false;
    }
}
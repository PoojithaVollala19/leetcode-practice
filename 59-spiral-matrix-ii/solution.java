// 0 ms | 42.6 MB
class Solution {
    public int[][] generateMatrix(int n) {
        int left=0,right=n-1,top=0,bottom=n-1;
        int[][] ans=new int[n][n];
        int k=1;
        while(top<=bottom && left<=right){
            for(int i=left;i<=right;i++)
                ans[top][i]=k++;
            top++;
            for(int i=top;i<=bottom;i++)
                ans[i][right]=k++;
            right--;
            if(top<=bottom)
            {
                for(int i=right;i>=left;i--)
                    ans[bottom][i]=k++;
                bottom--;
            }
            if(left<=right)
            {
                for(int i=bottom;i>=top;i--)
                    ans[i][left]=k++;
                left++;
            }


        }
        return ans;
        
    }
}
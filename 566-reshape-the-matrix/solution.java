// 1 ms | 46.8 MB
class Solution {
    public int[][] matrixReshape(int[][] mat, int r, int c) {
        int arr[][]=new int[r][c];
        int p=0,q=0;
        if(r*c!=mat.length*mat[0].length)
        return mat;
        else{
        for(int i=0;i<r;i++)
        {
            
            for(int j=0;j<c;j++)
            {
                arr[i][j]=mat[p][q];
                q++;
                if(q==mat[0].length){
                q=0;
                p++;
                }
            }
            
        }
        }
        return arr;
        
    }
}
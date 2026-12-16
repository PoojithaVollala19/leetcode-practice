// 0 ms | 42.8 MB
class Solution {
    public void rotate(int[][] matrix) {
        int left=0,right=matrix[0].length-1;
        int[][] copy= new int[matrix.length][matrix[0].length];
        int a=0;
        for(int i = 0; i < matrix.length; i++) {
            for(int j = 0; j < matrix[0].length; j++) {
                copy[i][j] = matrix[i][j];
            }
        }
        while(left<=right){
            int b=0;
            for(int i=copy.length-1;i>=0;i--)
            {
                matrix[a][b++]=copy[i][left];
            }
            a++;
            left++;
        }
    }
}
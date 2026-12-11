// 9 ms | 48.6 MB
class Solution {
    public int[][] merge(int[][] arr) {
        if(arr.length==0)
        return new int[0][0];
        Arrays.sort(arr, (a, b) -> Integer.compare(a[0], b[0]));
        int[][] news=new int[arr.length][arr[0].length];
        int k=0;
        int start=arr[0][0],end=arr[0][1];
        for(int i=0;i<arr.length-1;i++)
        {
            
            if(arr[i+1][0]<=end)
                {
                   end=Math.max(end,arr[i+1][1]);
                }
                else
                {
                    news[k][0]=start;
                    news[k][1]=end;
                    k++;
                    start=arr[i+1][0];
                    end=arr[i+1][1];
                }
        }
        news[k][0]=start;
        news[k][1]=end;

        return Arrays.copyOf(news,k+1);   
    }
}
// 1 ms | 42.1 MB
class Solution {
    public List<Integer> getRow(int rowIndex) {
        List<List<Integer>> ans=new ArrayList<>();
        
        for(int i=0;i<=rowIndex;i++)
        {
            List<Integer> row=new ArrayList<>();
            row.add(1);
            if(i>0)
            {
                for(int j=1;j<=i-1;j++)
                {
                    List<Integer> prev=ans.get(i-1);
                    row.add(prev.get(j-1)+prev.get(j));
                }
                row.add(1);
            }
            ans.add(row);
        }
        return ans.get(rowIndex);
    }
}
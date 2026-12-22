// 0 ms | 47.2 MB
class Solution {
    public int missingNumber(int[] nums) {
        int res=0,n=nums.length;
        for(int i=0;i<n;i++)
        {
            res=res^nums[i];
        }
        for(int i=0;i<=n;i++)
        {
            res=res^i;
        }
        return res;
    }
}
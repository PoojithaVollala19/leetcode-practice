// 2 ms | 71.5 MB
class Solution {
    public int[] productExceptSelf(int[] nums) {
        // int left[]=new int[nums.length];
        // int right[]=new int[nums.length];
        // left[0]=1;
        int pref=1,postf=1;
        int ans[]=new int[nums.length];
        for(int i=0;i<nums.length;i++)
        {
            ans[i]=pref;
            pref=pref*nums[i];
        }
        for(int i=nums.length-1;i>=0;i--)
        {
            ans[i]*=postf;
            postf=postf*nums[i];
        }
        
        return ans;
    }
}
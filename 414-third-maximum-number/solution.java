// 1 ms | 44.1 MB
class Solution {
    public int thirdMax(int[] nums) {
        long f=Long.MIN_VALUE,s=Long.MIN_VALUE,t=Long.MIN_VALUE;
        for(int i=0;i<nums.length;i++)
        {
            if(nums[i]==s || nums[i]==f|| nums[i]==t)
            continue;
            if(nums[i]>f)
            {
               t=s;
               s=f;
               f=nums[i];
            }
            else if(nums[i]>s)
            {
                t=s;
                s=nums[i];
            }
            else if(nums[i]>t) t=nums[i];
        }
        return (int)(t==Long.MIN_VALUE?f:t);
    }
    
}
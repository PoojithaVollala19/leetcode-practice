// 2 ms | 63 MB
class Solution {
    public int majorityElement(int[] nums) {
        int m=nums[0],count=1;
        for(int i=1;i<nums.length;i++)
        {
            if(count==0)
            {
                count++;
                m=nums[i];
            }
            else if(m==nums[i])
            count++;
            else count--;
        }
        return m;
    }
}
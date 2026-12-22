// 10 ms | 62.8 MB
class Solution {
    public int majorityElement(int[] nums) {
        // int n=0;
        if(nums.length==1)
        return nums[0];
        // for(int i=0;i<nums.length;i++)
        // {
        //     int count=1;
        //     for(int j=i+1;j<nums.length;j++)
        //     {
        //         if(nums[j]==nums[i])
        //         {
        //             count++;
        //             if(count>nums.length/2)
        //             return nums[i];
        //         }
        //     }
        // }
        // return 0;


        Arrays.sort(nums);
        int count=0;
        for(int i=0;i<nums.length-1;i++)
        {
            if(nums[i]==nums[i+1]){
            count++;
            if(count+1>nums.length/2)
            return nums[i];
            }

        
        else
        count=0;
        }
        return 0;
    }
}
// 5 ms | 268.4 MB
class Solution {
    public void rotate(int[] nums, int k) {
        k=k%nums.length;
        revers(nums,0,nums.length-1);
        revers(nums,0,k-1);
        revers(nums,k,nums.length-1);
    }
    public static void revers(int[] nums,int l,int r)
    {
        while(l<r)
        {
            int temp=nums[r];
            nums[r]=nums[l];
            nums[l]=temp;
            l++;
            r--;

        }
    }
}
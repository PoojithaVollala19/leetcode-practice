// 9 ms | 57.4 MB
class Solution {
    public List<Integer> findDuplicates(int[] nums) {
        List<Integer> l=new ArrayList();
        //HashSet<Integer> s=new HashSet<>();
        for(int i=0;i<nums.length;i++)
        {
            if(nums[Math.abs(nums[i])-1]>0)
            nums[Math.abs(nums[i])-1]=nums[Math.abs(nums[i])-1]*-1;
            else
            l.add(Math.abs(nums[i]));

        }
        return l;
    }
}
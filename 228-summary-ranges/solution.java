// 0 ms | 42.7 MB
class Solution {
    public List<String> summaryRanges(int[] nums) {
        List<String> ans = new ArrayList<>();
        int n = nums.length;
        int i = 0;

        while (i < n) {
            int j = i;
            while (j + 1 < n && nums[j + 1] == nums[j] + 1) {
                j++;
            }

            if (i == j) {
                ans.add(String.valueOf(nums[i]));
            } else {
                StringBuilder sb = new StringBuilder();
                sb.append(nums[i]).append("->").append(nums[j]);
                ans.add(sb.toString());
            }

            i = j + 1;
        }

        return ans;
        
    }
}
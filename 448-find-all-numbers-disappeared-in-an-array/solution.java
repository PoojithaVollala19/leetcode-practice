// 7 ms | 66.6 MB

class Solution {
    public List<Integer> findDisappearedNumbers(int[] nums) {

        List<Integer> arr = new ArrayList<>();

        // Step 1: Mark visited numbers
        for (int i = 0; i < nums.length; i++) {

            int index = Math.abs(nums[i]) - 1;

            nums[index] = -Math.abs(nums[index]);
        }

        // Step 2: Find unvisited positions
        for (int i = 0; i < nums.length; i++) {

            if (nums[i] > 0) {
                arr.add(i + 1);
            }
        }

        return arr;
    }
}

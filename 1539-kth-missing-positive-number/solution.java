// 1 ms | 44 MB
class Solution {
    public int findKthPositive(int[] arr, int k) {
        int i = 0, j = 1, c = 0;

        while (c < k) {
            if (i < arr.length && arr[i] == j) {
                i++;
            } else {
                c++;
                if (c == k)
                    return j;
            }
            j++;
        }
        return -1;
    }
}
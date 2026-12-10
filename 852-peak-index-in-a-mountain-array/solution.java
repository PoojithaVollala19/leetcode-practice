// 0 ms | 79.9 MB
class Solution {
    public int peakIndexInMountainArray(int[] arr) {
        int left=0,right=arr.length-1;
        int peak;

        while(left<right)
        {
            int mid=left+(right-left)/2;
             if(arr[mid]<arr[mid+1])
            left=mid+1;
            else
            right=mid;
           // else
        }
        return left;
    }
}
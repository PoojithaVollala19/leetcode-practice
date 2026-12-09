// 0 ms | 43.2 MB
// class Solution {
//     public int findMin(int[] nums) {
//         int left=0,right=nums.length-1;
//         while(left<=right)
//         {
//             int mid=left+(right-left)/2;
//             int min=mid;
//             if(nums[mid]<min)
//             return mid;
//             else if(nums[left]<=nums[mid]){
//                 if(target >= nums[left] && target < nums[mid])
//                 {
//                     right=mid-1;
//                 }
//                 else
//                 left=mid+1;
//             }
//             else
//             {
//                 if(target>nums[mid]&&target<=nums[right])
//                 left=mid+1;
//                 else
//                 right=mid-1;
//             }
            
//         }
//         return -1;

//     }
// }


class Solution {
    public int findMin(int[] nums) {
        int left=0,right=nums.length-1;
        int min=9999;
        while(left<right)
        {
            int mid=left+(right-left)/2;
            if(nums[mid]>nums[right])
            {
                left=mid+1;
            }
            else
            right=mid;



        }
        return nums[left];
    }
}

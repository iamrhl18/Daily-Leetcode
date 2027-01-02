class Solution {
    public int search(int[] nums, int target) {
        int low =0;
        int high = nums.length-1;
        while(low <= high){
            int mid = low + (high-low)/2;
            if(nums[mid]==target) return mid;
            else if(nums[low]<=nums[mid]){
                // first half is sorted 
                if(target>=nums[low] && target<nums[mid]){
                    // if target in that part 
                    high = mid-1;
                }
                else{
                    // Not in sorted part 
                    low = mid+1;
                }
            }
            else{
                //Second half is sorted 
                if(target>nums[mid] && target<=nums[high]){
                    // target in this range 
                    low = mid+1;
                }else{
                    high = mid-1;
                }
            }
        }
        return -1;
    }
}
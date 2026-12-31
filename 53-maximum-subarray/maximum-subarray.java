class Solution {
    public int maxSubArray(int[] nums) {
        int sum =0;
        int maxsum = Integer.MIN_VALUE;
        for(int n:nums){
            sum += n;
            maxsum = Math.max(maxsum,sum);
            if(sum<0) sum = 0;
        }
        return maxsum==Integer.MIN_VALUE?0:maxsum;
    }
}
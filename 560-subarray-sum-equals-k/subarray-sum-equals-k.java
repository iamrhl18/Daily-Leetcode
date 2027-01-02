class Solution {
    public int subarraySum(int[] nums, int k) {
        int sum =0;
        int count =0;
        Map<Integer,Integer> freq = new HashMap<>();
        freq.put(0,1);
        for(int num:nums){
            sum += num;
            int req = sum-k;
            if(freq.containsKey(req)){
                count += freq.get(req);
            }
            freq.put(sum , freq.getOrDefault(sum,0)+1);
        }
        return count;
    }
}
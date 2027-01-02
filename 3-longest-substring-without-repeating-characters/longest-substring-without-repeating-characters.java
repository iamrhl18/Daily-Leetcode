class Solution {
    public int lengthOfLongestSubstring(String s) {
        int low =0;
        int maxlength=0;
        Map<Character,Integer> map = new HashMap<>();
        for(int high=0;high<s.length();high++){
            if(map.containsKey(s.charAt(high))){
                low = Math.max(low,map.get(s.charAt(high))+1);
            }
            map.put(s.charAt(high),high);
            maxlength = Math.max(maxlength,high-low+1);
        }
        return maxlength;
    }
}
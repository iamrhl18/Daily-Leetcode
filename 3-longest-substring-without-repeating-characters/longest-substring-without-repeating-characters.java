class Solution {
    public int lengthOfLongestSubstring(String s) {
        if(s.length()==0) return 0;
        int maxlength = Integer.MIN_VALUE;
        int low =0;
        Set<Character> set = new HashSet<>();
        for(int high = 0;high<s.length();high++){
            while(set.contains(s.charAt(high))){
                set.remove(s.charAt(low));
                low++;
            }
            set.add(s.charAt(high));
            maxlength = Math.max(maxlength , high-low+1);
        }
        return maxlength;
    }
}
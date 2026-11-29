class Solution {
    public int characterReplacement(String s, int k) {
        int low=0;
        int res =0;
        int maxfreq = 0;
        int freq[] = new int[26];
        for(int high=0;high<s.length();high++){
            char ch = s.charAt(high);
            freq[ch-'A']++;
            maxfreq = Math.max(maxfreq,freq[ch-'A']);
            while((high-low+1)-maxfreq > k){
                freq[s.charAt(low)-'A']--;
                low++;
            }
            res = Math.max(res,high-low+1);


        }
        return res;
    }
}
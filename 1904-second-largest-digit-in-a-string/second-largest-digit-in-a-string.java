class Solution {
    public int secondHighest(String s) {
        int l = Integer.MIN_VALUE;
        int sl = Integer.MIN_VALUE;
        for(int i=0;i<s.length();i++){
            char ch = s.charAt(i);
            int num = ch-'0';
            if(num<0 || num>9) continue;
            if(num>l){
                sl = l;
                l=num;
            }
            else if(num>sl && num!=l){
                sl = num;
            }
        }
        return sl==Integer.MIN_VALUE?-1:sl;
    }
}
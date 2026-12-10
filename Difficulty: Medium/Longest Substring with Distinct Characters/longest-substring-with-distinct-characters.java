class Solution {
    public int longestUniqueSubstr(String s) {
        // code here
        int l=0,r=0,max_len=Integer.MIN_VALUE;
        HashSet<Character> hs=new HashSet<>();
        while(r<s.length()){
            char ch=s.charAt(r);
            while(hs.contains(ch)){
                hs.remove(s.charAt(l));
                l++;
            }
            hs.add(ch);
            max_len=Math.max(max_len,r-l+1);
            r++;
        }
        return max_len;
    }
}
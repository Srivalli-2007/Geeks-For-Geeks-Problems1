import java.util.*;
class Solution {
    public int longestKSubstr(String s, int k) {
        int ans=-1;
        int m=s.length();
        int l=0,r=0;
        HashMap<Character,Integer> hm=new HashMap<>();
        while(r<m){
            char ch1=s.charAt(r);
            hm.put(ch1,hm.getOrDefault(ch1,0)+1);
            while(hm.size()>k){
                char ch2=s.charAt(l);
                hm.put(ch2,hm.get(ch2)-1);
                if(hm.get(ch2)==0)
                    hm.remove(ch2);
                l++;
            }
            if(hm.size()==k)
                ans=Math.max(ans,r-l+1);
            r++;
        }
        return ans;
    }
}

import java.util.*;
class Solution {
    public int smallestSubstring(String s) {
        // code here
        int ans=Integer.MAX_VALUE;
        int start=-1,end=-1;
        int l=0,r=0;
        HashMap<Character,Integer> hm=new HashMap<>();
        while(r<s.length())
        {
            char ch=s.charAt(r);
            hm.put(ch,hm.getOrDefault(ch,0)+1);
            while(hm.size()==3)
            {
                if(r-l+1 < ans)
                {
                    ans=r-l+1;
                    start=l;
                    end=r;
                }
                char ch1=s.charAt(l);
                hm.put(ch1,hm.get(ch1)-1);
                if(hm.get(ch1)==0)
                    hm.remove(ch1);
                l++;
            }
            r++;
        }
        if(start==-1)
                    return -1;
        return ans;
    }
};

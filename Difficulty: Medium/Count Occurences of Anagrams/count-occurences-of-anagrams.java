import java.util.*;
class Solution {
    int search(String pat, String txt) {
        int ans=0;
        int n=txt.length();
        int m=pat.length();
        HashMap<Character,Integer> h1=new HashMap<>();
        HashMap<Character,Integer> h2=new HashMap<>();
        if(m>n) return ans;
        for(int i=0;i<m;i++){
            char ch1=pat.charAt(i);
            h1.put(ch1,h1.getOrDefault(ch1,0)+1);
            char ch2=txt.charAt(i);
            h2.put(ch2,h2.getOrDefault(ch2,0)+1);
        }
        if(h1.equals(h2)) ans++;
        for(int j=m;j<n;j++){
            char ch1=txt.charAt(j-m);
            h2.put(ch1,h2.get(ch1)-1);
            if(h2.get(ch1)==0) h2.remove(ch1);
            char ch2=txt.charAt(j);
            h2.put(ch2,h2.getOrDefault(ch2,0)+1);
            if(h1.equals(h2)) ans++;
        }
        return ans;
    }
}

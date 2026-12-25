import java.util.*;
class Solution {
    public int KOneSubstr(String s, int k) {
        return atMost(s, k) - atMost(s, k - 1);
    }
    int atMost(String s, int k) {
        if (k < 0)
            return 0;
        int n = s.length();
        int l = 0, r = 0, c = 0, ones = 0;
        while (r < n) {
            if (s.charAt(r) == '1')
                ones++;
            while (ones > k) {
                if (s.charAt(l) == '1')
                    ones--;
                l++;
            }
            c += r - l + 1;
            r++;
        }
        return c;
    }
}
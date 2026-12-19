
import java.util.*;

class Solution {
    public int countSubstr(String s, int k) {
        int c1 = 0, c2 = 0;
        int l1 = 0, l2 = 0;

        HashMap<Character, Integer> hm1 = new HashMap<>();
        HashMap<Character, Integer> hm2 = new HashMap<>();

        for (int r = 0; r < s.length(); r++) {
            char ch = s.charAt(r);

            // At most K distinct characters
            hm1.put(ch, hm1.getOrDefault(ch, 0) + 1);

            while (hm1.size() > k) {
                char ch1 = s.charAt(l1);
                hm1.put(ch1, hm1.get(ch1) - 1);

                if (hm1.get(ch1) == 0)
                    hm1.remove(ch1);

                l1++;
            }

            c1 += r - l1 + 1;

            // At most K-1 distinct characters
            hm2.put(ch, hm2.getOrDefault(ch, 0) + 1);

            while (hm2.size() > k - 1) {
                char ch1 = s.charAt(l2);
                hm2.put(ch1, hm2.get(ch1) - 1);

                if (hm2.get(ch1) == 0)
                    hm2.remove(ch1);

                l2++;
            }

            c2 += r - l2 + 1;
        }

        return c1 - c2;
    }
}

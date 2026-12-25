
import java.util.*;

class Solution {
    int maxLength(int arr[]) {

        HashMap<Integer, Integer> map = new HashMap<>();

        int sum = 0;
        int maxLen = 0;

        // Initially store prefix sum 0 at index -1
        map.put(0, -1);

        for (int i = 0; i < arr.length; i++) {

            // Calculate prefix sum
            sum += arr[i];

            // If prefix sum already exists
            if (map.containsKey(sum)) {

                int len = i - map.get(sum);
                maxLen = Math.max(maxLen, len);

            } else {

                // Store only the first occurrence
                map.put(sum, i);
            }
        }

        return maxLen;
    }
}

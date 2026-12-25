
import java.util.*;

class Solution {
    public int exactlyK(int arr[], int k) {
        return atMost(arr, k) - atMost(arr, k - 1);
    }

    int atMost(int arr[], int k) {
        if (k < 0) return 0;

        HashMap<Integer, Integer> map = new HashMap<>();

        int left = 0;
        int count = 0;

        for (int right = 0; right < arr.length; right++) {

            // Add the current element
            map.put(arr[right], map.getOrDefault(arr[right], 0) + 1);

            // Shrink the window if distinct count exceeds k
            while (map.size() > k) {
                map.put(arr[left], map.get(arr[left]) - 1);

                if (map.get(arr[left]) == 0) {
                    map.remove(arr[left]);
                }

                left++;
            }

            // Count all valid subarrays ending at right
            count += right - left + 1;
        }

        return count;
    }
}

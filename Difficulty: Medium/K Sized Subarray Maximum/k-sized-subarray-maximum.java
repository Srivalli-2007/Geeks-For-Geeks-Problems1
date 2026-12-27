import java.util.*;

class Solution {
    public ArrayList<Integer> maxOfSubarrays(int[] arr, int k) {

        ArrayList<Integer> result = new ArrayList<>();

        // Max Heap: stores indices based on their array values
        PriorityQueue<Integer> pq =
            new PriorityQueue<>((a, b) -> Integer.compare(arr[b], arr[a]));

        for (int i = 0; i < arr.length; i++) {

            // Insert current index
            pq.add(i);

            // Remove indices outside the current window
            while (!pq.isEmpty() && pq.peek() <= i - k) {
                pq.poll();
            }

            // Store maximum when window size becomes k
            if (i >= k - 1) {
                result.add(arr[pq.peek()]);
            }
        }

        return result;
    }
}
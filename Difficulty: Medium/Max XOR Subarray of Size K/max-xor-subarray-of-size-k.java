class Solution {
    public int maxSubarrayXOR(int[] arr, int k) {

        int n = arr.length;

        int xor = 0;
        int max_xor = 0;
        int l = 0;

        for(int r = 0; r < n; r++) {

            // Add current element
            xor = xor ^ arr[r];

            // When window size becomes k
            if(r - l + 1 == k) {

                // Update maximum XOR
                max_xor = Math.max(max_xor, xor);

                // Remove outgoing element
                xor = xor ^ arr[l];

                l++;
            }
        }

        return max_xor;
    }
}
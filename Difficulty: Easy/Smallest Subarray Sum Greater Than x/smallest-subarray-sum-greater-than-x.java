class Solution {
    public int smallestSubWithSum(int[] arr, int x) {
        int n = arr.length;
        int l = 0, r = 0;
        int sum = 0;
        int minLen = Integer.MAX_VALUE;
        while (r < n) {
            sum += arr[r];
            while (sum > x) {
                minLen = Math.min(minLen, r - l + 1);
                sum -= arr[l];
                l++;
            }
            r++;
        }
        return minLen == Integer.MAX_VALUE ? 0 : minLen;
    }
}

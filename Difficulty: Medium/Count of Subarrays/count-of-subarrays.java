class Solution {
    public int countSubarray(int[] arr, int k) {
        int n = arr.length;
        long mod = 1000000007L;
        long total = (long)n * (n + 1) / 2;
        long valid = 0;
        long len = 0;
        for(int i = 0; i < n; i++) {

            if(arr[i] <= k) {
                len++;
            }
            else {
                len = 0;
            }

            valid += len;
        }

        long ans = (total - valid) % mod;

        return (int)ans;
    }
}
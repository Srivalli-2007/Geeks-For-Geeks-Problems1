class Solution {
    public int countSubarray(int[] arr, int l, int r) {
        return atMost(arr, r) - atMost(arr, l - 1);
    }

    int atMost(int[] arr, int k) {
        int n = arr.length;
        int sum = 0, c = 0;
        int left = 0, right = 0;
        while (right < n) {
            sum += arr[right];
            while (sum > k) {
                sum -= arr[left];
                left++;
            }
            c += right - left + 1;
            right++;
        }
        return c;
    }
}
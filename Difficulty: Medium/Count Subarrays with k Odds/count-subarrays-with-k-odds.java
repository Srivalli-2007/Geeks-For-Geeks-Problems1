
class Solution {

    public static int atMost(int[] arr, int k) {

        if(k < 0) {
            return 0;
        }

        int n = arr.length;
        int l = 0, r = 0;
        int c = 0, count = 0;

        while(r < n) {

            if(arr[r] % 2 != 0) {
                c++;
            }

            while(c > k) {

                if(arr[l] % 2 != 0) {
                    c--;
                }

                l++;
            }

            count += r - l + 1;

            r++;
        }

        return count;
    }

    public static int countSubarrays(int[] arr, int k) {

        return atMost(arr, k) - atMost(arr, k - 1);
    }
}

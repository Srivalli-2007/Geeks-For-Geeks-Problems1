class Solution {
    public int countSubarray(int[] arr, int k) {
        // code here
        int n=arr.length;
        int l=0,r=0;
        long prod=1;
        int count=0;
        if(k<=1){
            return 0;
        }
        while(r<n){
            prod*=arr[r];
            while(prod >= k) {
                prod /= arr[l];
                l++;
            }
            count += r - l + 1;
            r++;
        }
        return count;
    }
}
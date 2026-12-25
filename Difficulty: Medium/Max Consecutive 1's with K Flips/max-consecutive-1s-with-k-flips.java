class Solution {
    public int maxOnes(int arr[], int k) {
        // code here
        int n=arr.length;
        int l=0,r=0,c=0,max_len=0;
        while(r<n){
            if(arr[r]==0)
                c++;
            if(c>k){
                if(arr[l]==0)   c--;
                l++;
            }
            max_len=Math.max(max_len,r-l+1);
            r++;
        }
        return max_len;
    }
}
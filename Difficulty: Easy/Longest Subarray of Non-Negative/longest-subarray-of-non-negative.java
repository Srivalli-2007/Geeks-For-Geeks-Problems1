class Solution {
    public int longestSubarray(int arr[]) {
        // code here
        int n=arr.length;
        int count=0,max_len=0;
        for(int i=0;i<n;i++){
            if(arr[i]>=0){
                count++;
            }
            else{
                count=0;
            }
            max_len=Math.max(max_len,count);
        }
        return max_len;
    }
}
class Solution {
    public static int maxEvenOdd(int[] arr) {
        //  code here
        int n=arr.length;
        int max_len=1,count=1;
        for(int i=1;i<n;i++){
            if(arr[i]%2 != arr[i-1]%2){
                count++;
            }
            else{
                count=1;
            }
            max_len=Math.max(max_len,count);
        }
        return max_len;
    }
}
class Solution {
    public boolean subArrayExists(int arr[]) {
        // code here
        int n=arr.length;
        int sum=0;
        HashSet<Integer> hs=new HashSet<>();
        for(int i=0;i<n;i++){
            sum+=arr[i];
            if(sum==0){
                return true;
            }
            if(hs.contains(sum)){
                return true;
            }
            else{
                hs.add(sum);
            }
        }
        return false;
    }
}
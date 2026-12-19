class Solution {
    public int totalElements(int[] arr) {
        // code here
        int n = arr.length;
                int ans=-1;
                int l=0,r=0;
                HashMap<Integer, Integer> h1 = new HashMap<>();
                while(r < n) {
                    h1.put(arr[r], h1.getOrDefault(arr[r], 0) + 1);
                    while (h1.size() > 2) {
                        h1.put(arr[l], h1.get(arr[l]) - 1);
                        if (h1.get(arr[l]) == 0)
                            h1.remove(arr[l]);
                        l++;
                    }
                    if(h1.size()<=2)
                        ans=Math.max(ans,r-l+1);
                    r++;
                }
                return ans;
    }
}
class Solution {
    public int maxSubarraySum(int[] arr, int k) {
        // Code here
        int sum=0;
        for(int i=0;i<k;i++){
            sum+=arr[i];
        }
        int maxsum=sum;
        for(int j=k;j<arr.length;j++){
            sum+=arr[j];
            sum-=arr[j-k];
            maxsum=Math.max(sum,maxsum);
        }
        return maxsum;
        
    }
}
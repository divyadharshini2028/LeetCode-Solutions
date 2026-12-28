class Solution {
    public double findMaxAverage(int[] nums, int k) {
        int l=nums.length;
        double sum=0;
        double max=nums[0];
        for(int i=0;i<k;i++){
            sum+=nums[i];
        }
        max=sum;

        for(int i=k;i<l;i++){
            sum=(sum-nums[i-k]+nums[i]);
            max=Math.max(sum,max);
        }
        return max/k;    
    }
}
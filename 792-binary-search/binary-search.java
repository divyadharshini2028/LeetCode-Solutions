class Solution {
    public int search(int[] nums, int target) {
        int len=nums.length;
        int l=0;
        int r=len-1;
        while(l<=r){
            int mid=(l+r)/2;
            if(nums[mid]>target){
                r=mid-1;
            }
            else if(target>nums[mid]){
                l=mid+1;
            }
            else if(nums[mid]==target){
                return mid;
            }
           // return -1;
        }
        return -1;
    }

}
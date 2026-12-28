class Solution {
    public boolean containsNearbyDuplicate(int[] nums, int k) {
        HashSet<Integer> set=new HashSet<>();
        int l=nums.length;
        for(int i=0;i<l;i++){
            if(set.contains(nums[i])){
                return true;
            }
            set.add(nums[i]);

            if(set.size()>k){
                set.remove(nums[i-k]);
            }
        }
        return false;
        
    }
}
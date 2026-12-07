class Solution {
    public int removeDuplicates(int[] nums) {
        int r=0;
        for(int w=1;w<nums.length;w++){
            if(nums[w]!=nums[r]){
                int t=nums[r+1];
                nums[r+1]=nums[w];
                nums[w]=t;
                r++;
            }
        }
        return r+1;
    }
}
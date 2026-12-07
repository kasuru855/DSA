class Solution {
    public int removeElement(int[] nums, int val) {
        int r=0,count=0;
        for(int w=0;w<nums.length;w++){
            if(nums[w]!=val){
                int t=nums[r];
                nums[r]=nums[w];
                nums[w]=t;
                r++;
                count++;
            }
        }
        return count;
    }
}
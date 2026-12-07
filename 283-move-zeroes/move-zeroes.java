class Solution {
    public void moveZeroes(int[] nums) {
        int read=0;
        for(int write=0;write<nums.length;write++){
            if(nums[write]!=0){
                int t=nums[read];
                nums[read]=nums[write];
                nums[write]=t;
                read++;
            }
        }
    }
}
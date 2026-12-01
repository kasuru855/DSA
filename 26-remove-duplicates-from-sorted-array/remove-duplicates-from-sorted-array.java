class Solution {
    public int removeDuplicates(int[] nums) {
        int l=0;
        for(int r=0;r<nums.length;r++){
            if(nums[r]!=nums[l]){
                int temp=nums[l+1];
                nums[l+1]=nums[r];
                nums[r]=temp;
                l++;
            }
        }
        return l+1;
    }
}
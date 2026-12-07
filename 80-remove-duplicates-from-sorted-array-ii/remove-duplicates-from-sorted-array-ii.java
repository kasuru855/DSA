class Solution {
    public int removeDuplicates(int[] nums) {
        int r=0,flag=0,count=0;
        for(int w=1;w<nums.length;w++){
            if(nums[w]==nums[r]&&flag!=1){
                int t=nums[r+1];
                nums[r+1]=nums[w];
                nums[w]=t;
                r++;
                flag=1;
                count++;

            }else if(nums[w]!=nums[r]){
                int t=nums[r+1];
                nums[r+1]=nums[w];
                nums[w]=t;
                r++;
                flag=0;
                count++;
            }else{
                continue;
            }
        }
        return count+1;
    }
}
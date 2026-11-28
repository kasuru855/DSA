class Solution {
    public int[] runningSum(int[] nums) {
        int[] prev=new int[nums.length];
        int current=0;
        for(int i=0;i<nums.length;i++){
            prev[i]=current+nums[i];
            current=prev[i];
        }
        return prev;
        
    }
}
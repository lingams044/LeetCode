class Solution {
    public int removeDuplicates(int[] nums) {
        int n = nums.length;
        int j=0;
        if(n==1){
            return 1;
        }
        if(n==2 && nums[n-2]==nums[n-1]){
            nums[n-2]=nums[n-1];
            return 1;
        }
        for(int i=0;i<n-1;i++){
            if(nums[i]!=nums[i+1]){
                nums[j]=nums[i];
                j++;
            }
        }
            nums[j]=nums[n-1];
            j++;
        
        return j;
    }
}
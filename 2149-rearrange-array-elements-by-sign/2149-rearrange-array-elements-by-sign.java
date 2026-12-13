class Solution {
    public int[] rearrangeArray(int[] nums) {
        int n=nums.length;
        int l=0,j=1,k=0;
        int[] arr = new int[n];
        Arrays.fill(arr,0);
       for(int i=0;i<n;i++){
        if(nums[i]>0){
            arr[l]=nums[i];
            l+=2;
        }
        else{
            arr[j]=nums[i];
            j+=2;
        }
       }
       return arr; 
    }
}
class Solution {
    public int[] sortArrayByParity(int[] nums) {
        int  N=nums.length;
        
        int temp=0;
        for(int i=0;i<N-1;i++)
        {
            for(int j=i+1;j<N;j++)
            {
            if(nums[i]%2!=0)
            {
             temp=nums[i];
             nums[i]=nums[j];
             nums[j]=temp;   
            }
            }
        }
        return nums;
    }
}
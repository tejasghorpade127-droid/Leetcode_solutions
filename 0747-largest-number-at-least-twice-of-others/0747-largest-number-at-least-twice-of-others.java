class Solution {
    public int dominantIndex(int[] nums) {
        int N = nums.length;
        int max=0;
        int index=0;
        for(int i=0;i<N;i++)
        {
            if(nums[i] > max)
            {
                max = nums[i];
                index = i;
            }
        }
        
        for(int j=0;j<N;j++)
        {
            if(max<nums[j]*2 && max!=nums[j])
            {
                return -1;
            }
        }
        

        return index;
    }
}
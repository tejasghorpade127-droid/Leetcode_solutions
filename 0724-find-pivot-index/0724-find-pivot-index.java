class Solution {
    public int pivotIndex(int[] nums) {
        int N = nums.length;
        int rs=0;
        for(int i=0;i<N;i++)
        {
            rs+=nums[i];
        }

        int ls=0;

        for (int j=0;j<N;j++)
        {
            if(ls==rs-nums[j])
            {
                return j;
            }

            ls+=nums[j];
            rs-=nums[j];
        }
        return -1;
    }
}
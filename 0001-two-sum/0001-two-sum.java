class Solution {
    public int[] twoSum(int[] nums, int target) {
        int N = nums.length;

        
        int[] arr = new int[2];
        for(int i=0;i<N-1;i++)
        {
            for(int j=i+1;j<N;j++)
            {
                if(nums[i]+nums[j]==target)
                {
                    arr[0]=i;
                    arr[1]=j;
                }
            }
        }
        return arr;
    }
}
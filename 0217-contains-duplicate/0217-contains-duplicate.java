class Solution {
    public boolean containsDuplicate(int[] nums) {
        int N = nums.length;
        Arrays.sort(nums);
        int i=0;

        while(i<N-1)
        {
            if(nums[i]==nums[i+1])
            {
                return true;
            }
            i+=1;
        }
       return false;
        
    }
}
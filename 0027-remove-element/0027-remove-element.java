class Solution {
    public int removeElement(int[] nums, int val) {
        int N=nums.length;
        int [] arr = new int[N];
        int len=0;
        int count=0;
        for(int i=0;i<N;i++)
        {
            if(nums[i]!=val)
            {
                arr[len]=nums[i];
                len+=1;
            }
        }
        for(int j=0;j<len;j++)
        {
            nums[j]=arr[j];
            count+=1;
        }
        return(count);

    }
}
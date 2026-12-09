class Solution {
    public int removeDuplicates(int[] nums) {
        int N=nums.length;
        int[] arr = new int[N];
        
        int len=1;
        arr[0]=nums[0];
        for(int i=1;i<N;i++)
        {
            if(nums[i-1]!=nums[i])
            {
                arr[len]=nums[i];
                len+=1;
               
            }
        }
       
        for(int j=0;j<len;j++)
        {
            nums[j]=arr[j];
        }
        return(len);
    }
}
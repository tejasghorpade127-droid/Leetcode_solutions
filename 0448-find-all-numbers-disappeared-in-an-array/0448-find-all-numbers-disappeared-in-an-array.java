class Solution {
    public List<Integer> findDisappearedNumbers(int[] nums) {
        Set<Integer> set = new HashSet<>();
        int N=nums.length;

        for(int i=0;i<N;i++)
        {
            set.add(nums[i]);
        }

        List<Integer> res = new LinkedList<>();

        for(int j=1;j<=N;j++)
        {
            if(!set.contains(j))
            {
                res.add(j);
            }
        }
        return res;
    }
}
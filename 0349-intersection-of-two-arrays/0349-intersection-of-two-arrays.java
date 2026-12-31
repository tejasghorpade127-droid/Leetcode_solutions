class Solution {
    public int[] intersection(int[] nums1, int[] nums2) {
        Arrays.sort(nums1);
        Arrays.sort(nums2);
        int n = nums1.length;
        int m = nums2.length;
        ArrayList<Integer> arr = new ArrayList<>();

        for(int i=0;i<nums1.length;i++)
        {
            for(int j=0;j<nums2.length;j++)
            {
                if(nums1[i]==nums2[j])
                {
                  if(!arr.contains(nums1[i]))
                    {
                        arr.add(nums1[i]);
                    }
                    break;  
                }
               
            }
        }

        int[] res = new int[arr.size()];
        for(int k=0;k<arr.size();k++)
        {
            res[k]=arr.get(k);
        }
        return res;
    }
}
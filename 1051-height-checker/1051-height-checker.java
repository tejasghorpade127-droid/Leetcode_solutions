class Solution {
    public int heightChecker(int[] heights) {
        int N=heights.length;
        int[] d= new int[N];
        int count=0;

        for(int i=0;i<N;i++)
        {
            d[i]=heights[i];
        }
        Arrays.sort(d);

        for(int j=0;j<N;j++)
        {
            if(d[j]!=heights[j])
            {
                count+=1;
            }
        }
        return count;
        
    }
}
class Solution {
    public List<Integer> spiralOrder(int[][] matrix) {
        int N = matrix.length;
        List<Integer> res = new ArrayList<>();
        int i=0;
        int j=-1;

        int n = matrix.length;
        int m = matrix[0].length;

        int dir = 1;

        while(m>0 && n>0)
        {
            for(int k=0;k<m;k++)
            {
                j+=dir;
                res.add(matrix[i][j]);
            }

            n-=1;

            for(int k=0;k<n;k++)
            {
                i+=dir;
                res.add(matrix[i][j]);
            }

            m-=1;
            dir *= -1;
           
            
        }
        return res;
    }
}
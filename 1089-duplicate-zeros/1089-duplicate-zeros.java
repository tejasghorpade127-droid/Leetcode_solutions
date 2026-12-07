class Solution {
    public void duplicateZeros(int[] arr) {
        int N = arr.length;
        int[] d = new int [N];
        int s=0;
        int j=0;
        while(s<N && j<N)
        {
            if(arr[s]==0)
            {
                d[j]=0;
                j+=1;
                if(j<N)
                {
                d[j]=0;
                }
                j+=1;
                s+=1;
            }
            else
            {
                d[j]=arr[s];
                j+=1;
                s+=1;
            }
        }
        for(int i=0;i<N;i++)
        {
            arr[i]=d[i];
        }
    }
}
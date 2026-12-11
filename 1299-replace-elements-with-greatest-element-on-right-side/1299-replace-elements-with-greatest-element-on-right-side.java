class Solution {
    public int[] replaceElements(int[] arr) {
        int N=arr.length;
        
        int temp=0;
        for(int i=0;i<N-1;i++)
        {
            int max=-1;
            for(int j=i+1;j<N;j++)
            {
                if(arr[j]>max)
                {
                    max=arr[j];
                }
            }
            arr[i]=max;
        }
        temp=arr[N-1];
        arr[N-1]=-1;
        
        return arr;
    }
}
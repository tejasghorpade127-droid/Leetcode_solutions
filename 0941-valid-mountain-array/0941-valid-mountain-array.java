class Solution {
    public boolean validMountainArray(int[] arr) {
        int N= arr.length;
        int max=0;
        if(N<3)
        {
            return false;
        }
        int i=0;

        while(i<N-1 && arr[i]<arr[i+1])
        {
            i++;
        }

        if(i==0 || i==N-1)
        {
            return false;
        }

        while(i<N-1 && arr[i]>arr[i+1])
        {
            i++;
        }
        return i==N-1;
    }
}
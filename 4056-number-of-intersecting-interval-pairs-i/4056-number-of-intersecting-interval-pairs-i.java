class Solution {
    public int countIntersectingIntervals(int[][] intervals) {
        int count=0;
        int n=intervals.length;
        for(int k=0;k<n;k++)
        {
            int[] start=intervals[k];
            for(int i=k+1;i<n;i++)
        {
            int[] a=intervals[i];
            if(start[0]<=a[1]&&a[0]<=start[1])
            {
                count++;
                
            }
            
        }
        }
        return count;
    }
}
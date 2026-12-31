class Solution {
    public int findCenter(int[][] edges) {
    int n=edges.length;
    int v=n+1;
    int[] degree=new int[v+1];
    Arrays.fill(degree,0);
    for(int i=0;i<n;i++)
    {
        int a=edges[i][0];
        int b=edges[i][1];
        degree[a]++;
        degree[b]++;
    }
    for(int i=0;i<v+1;i++)
    {
        if(degree[i]==n)
        return i;
    }
    return -1;
    }
}
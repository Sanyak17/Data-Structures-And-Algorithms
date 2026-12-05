class Solution 
{
    int n;
    int m;
    public int[][] floodFill(int[][] image, int sr, int sc, int color) 
    {
        int srccolor=image[sr][sc];
        n=image.length;
        m=image[0].length;
        if(srccolor==color)
        return image;
        dfs(sr,sc,image,srccolor,color);
        return image;
    }
    public void dfs(int r,int c,int[][] copy,int srccolor,int finalcolor)
    {
        copy[r][c]=finalcolor;
        int[] dr={1,0,0,-1};
        int[] dc={0,-1,1,0};
        for(int i=0;i<4;i++)
        {
            int nr=r+dr[i];
            int nc=c+dc[i];
            if(nr>=0 && nr<n && nc>=0 && nc<m && copy[nr][nc]==srccolor)
            dfs(nr,nc,copy,srccolor,finalcolor);
        }
    }
}
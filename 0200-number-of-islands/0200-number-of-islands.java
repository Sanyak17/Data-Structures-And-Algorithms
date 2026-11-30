class Solution
{
    static int m;
    static int n;
    static class Pair
    {
        int row;
        int col;
        Pair(int row,int col)
        {
            this.row=row;
            this.col=col;
        }
    }
    public int numIslands(char[][] grid) 
    {
        m=grid.length;
        n=grid[0].length;
        int count=0;
        boolean[][] vis=new boolean[m][n];
        for(int i=0;i<m;i++)
        {
            for(int j=0;j<n;j++)
            {
                if(grid[i][j]=='1'&& !vis[i][j])
                {
                    bfs(i,j,grid,vis);
                    count++;
                }
            }
        }
        return count;
    }
    public static void bfs(int row,int col,char[][] grid,boolean[][] vis)
    {
        Queue<Pair> q=new LinkedList<>();
        q.offer(new Pair(row,col));
        vis[row][col]=true;
        int[] dr = {-1, 0, 1, 0};
        int[] dc = {0, 1, 0, -1};
        while(!q.isEmpty())
        {
            Pair p=q.poll();
            int r=p.row;
            int c=p.col;
            for(int i=0;i<4;i++)
            {       
                int nr=r+dr[i];
                int nc=c+dc[i];
                    if(nr>=0 && nr<m && nc>=0 && nc<n && grid[nr][nc]=='1' && vis[nr][nc]==false)
                    {
                        vis[nr][nc]=true;
                        q.offer(new Pair(nr,nc));
                    }
            }
            
        }
    }
}
// using dfs
// class Solution 
// {
//     static int n;
//     static int m;
//     public int numIslands(char[][] grid)
//     {
//         n=grid.length;
//         m=grid[0].length;
//         boolean[][] vis=new boolean[n][m];
//         int compo=0;
//         for(int i=0;i<n;i++)
//         {
//             for(int j=0;j<m;j++)
//             {
//                 if(grid[i][j]=='1'&& !vis[i][j])
//                 {
//                     dfs(i,j,grid,vis);
//                     compo++;
//                 }
//             }
//         }
//         return compo;
//     }
//     public static void dfs(int row,int col, char[][] grid,boolean[][] vis)
//     {
//         vis[row][col]=true;
//         int[] dr={-1,0,0,1};
//         int[] dc={0,1,-1,0};
//         for(int i=0;i<4;i++)
//         {
//             int nr=row+dr[i];
//             int nc=col+dc[i];
//             if(nr>=0 && nr<n && nc>=0 && nc<m)
//             {
//                 if(!vis[nr][nc]&& grid[nr][nc]=='1')
//                 {
//                     dfs(nr,nc,grid,vis);
//                 }
//             }
//         }
//     }
// }
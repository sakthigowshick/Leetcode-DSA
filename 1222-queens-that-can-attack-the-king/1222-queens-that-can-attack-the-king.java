class Solution {
    public List<List<Integer>> queensAttacktheKing(int[][] queens, int[] king) {
        List<List<Integer>> ans=new ArrayList<>();
        int[][] box=new int[8][8];
        for(int[] q:queens)
        {
            box[q[0]][q[1]]=1;
        }
        int[][] dir={ {-1,0},{1,0},{0,-1},{0,1},
                    {-1,-1},{-1,1},{1,-1},{1,1}};
        for(int[] d:dir)
        {
            int r=king[0]+d[0];
            int c=king[1]+d[1];
            while(r>=0 && r<8 && c>=0 && c<8)
            {
                if(box[r][c]==1)
                {
                    ans.add(Arrays.asList(r,c));
                    break;
                }
                r+=d[0];
                c+=d[1];
            }
        }
        return ans;
    }
}
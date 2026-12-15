class Solution {
    public int[] findDiagonalOrder(int[][] mat) {
        int R=mat.length;
        int C=mat[0].length;
        int[] res=new int[R*C];
        int i=0;
        for(int diag=0;diag<R+C-1;diag++)
        {
            if(diag%2==0)
            {
                int r=(diag<R)?diag:R-1;
                int c=(diag<R)?0:diag-R+1;
                while(r>=0 && c<C)
                {
                    res[i++]=mat[r][c];
                    r--;
                    c++;
                }
            }
            else
            {
                int r=(diag<C)?0:diag-C+1;
                int c=(diag<C)?diag:C-1;
                while(c>=0 && r<R)
                {
                    res[i++]=mat[r][c];
                    c--;
                    r++;
                }
            }
        }
        return res;
    }
}
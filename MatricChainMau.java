import java.util.Arrays;

public class MatricChainMau {
    public static void main(String[] args) {
        int[] arr = {10,20,30,40,50};
        int[][] dp = new int[arr.length][arr.length];

        for(int[] row : dp)
        {
            Arrays.fill(row, -1);
        }
        
        System.out.println(sub(1,4,arr,dp));
    }

    public static int sub(int i,int j,int[] arr,int[][] dp)
    {
        if(i==j) return 0;

        if(dp[i][j]!=-1) return dp[i][j];

        int min = Integer.MAX_VALUE;
        for(int k=i;k<=j-1;k++)
        {
            int steps = (arr[i-1]*arr[k]*arr[j]) + sub(i,k,arr,dp)+sub(k+1,j,arr,dp);

            min = Math.min(min, steps);
        }
        return dp[i][j] = min;
    }
}
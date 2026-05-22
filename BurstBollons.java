public class BurstBollons {
    public static void main(String[] args) {
        int[] arr = {3,1,5,8};
        int n = arr.length;
        
        int[] nums = new int[n+2];
        nums[0]=1;
        nums[n+1]=1;
        
        for(int i=1;i<=n;i++)
        {
            nums[i]=arr[i-1];
        }
        
        for(int i=0;i<nums.length;i++)
        {
            System.out.print(nums[i]);
        }
        System.out.println();
        
        int res = sub(1,n,nums,n);
        System.out.println(res);
    }

    public static int sub(int i,int j,int[] arr,int n)
    {
        if(i>j) return 0;
        int count = 0;
        int max = Integer.MIN_VALUE;

        for(int k=i;k<=j;k++)
        {
            count = (arr[i-1]*arr[k]*arr[j+1]) +sub(i,k-1,arr,n)+ sub(k+1,j,arr,n);

            max = Math.max(count,max);
        }
    
        return max;
    }
}

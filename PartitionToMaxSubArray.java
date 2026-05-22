public class PartitionToMaxSubArray {
    public static void main(String[] args) {
        int[] arr = {1,15,7,9,2,5,10};
        System.out.println(sub(0,arr,3));
    }

    public static int sub(int i,int[] arr,int k)
    {
        if(i==arr.length)
            return 0;
        int count =0;
        int len =0;
        int max = Integer.MIN_VALUE;
        int sum = 0;

        for(int j=0;j<=j+k;j++)
        {
            len++;
            max = Math.max(max, arr[j]);

            count = (max*len) + sub(j+1,arr,k);

            sum = Math.max(sum,count);
        }
        return sum;
    }
}

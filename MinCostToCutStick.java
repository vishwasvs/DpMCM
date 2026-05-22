public class MinCostToCutStick {
    public static void main(String[] args) {
        int n=7;
        int[] cuts = {1,3,4,5};

        System.out.println(sub(0,7,n,cuts));
    }

    public static int sub(int i,int j,int n,int[] arr)
    {
        int count = 0;
        int min = Integer.MAX_VALUE;
        boolean found = false;

        for(int k : arr)
        {
            if(k>i && k<j)
            {
                found = true;
                count = (j-i) + sub(i,k,n,arr) + sub(k,j,n,arr);
                min = Math.min(min,count);
            }
             
        }

        return found?min:0;
    }
}

public class PalindromePartitioning {
    public static void main(String[] args) {
        String s = "aab";
        System.out.println(sub(0,s.length()-1,s));
    }

    public static int sub(int i,int j,String s)
    {
        if(i==j || i>j)
            return 0;

        if(isPalindrome(i,j,s))
            return 0;

        int count = 0;
        int min = Integer.MAX_VALUE;
        for(int k=i;k<j;k++)
        {
            count = 1+sub(i,k,s)+sub(k+1,j,s);

            min = Math.min(min, count);
        }

        return min;
    }

    public static boolean isPalindrome(int l,int r,String s)
    {
        while(l<=r)
        {
            if(s.charAt(l)!=s.charAt(r))
            {
                return false;
            }
            l++;
            r--;
        }
        return true;
    }
}

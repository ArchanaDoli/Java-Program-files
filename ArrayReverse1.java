class ArrayReverse1
{
    public static int revArray(int n)
    {
        int rev=0;
        while(n>0)
        {
         int digit=n%10;
         rev=rev*10+digit;
         n=n/10;
        }
        return rev;
    }
        public static void main(String[] args){
        int[] arr={134,674,454,901};
        for(int i=0;i<arr.length;i++)
        {
            System.out.println(revArray(arr[i])+ " ");
        }
    }
    
}
import java.util.Scanner;
class Array2
{
    public static void main(String args[])
    {
        int[] arr= {70,84,56,17,89,22};
        /*int max=arr[0];
        for( int i=1;i<arr.length;i++)
        {
            if(arr[i] >  max)
            {
                max=arr[i];
            }
        }
        System.out.println(max);
        */
        int fmax=Integer.MIN_VALUE;
        int smax=Integer.MIN_VALUE;

        for(int ele:arr)
        {

            if(ele>fmax)
        {
            smax=fmax;
            fmax=ele;
        }
        else if(ele>fmax && ele!=fmax)
        {
            smax=ele;
        }
     }
    if(smax==Integer.MIN_VALUE)
    {
       System.out.println(-1);
    }
    else{
        System.out.println(smax);
    }
}
}
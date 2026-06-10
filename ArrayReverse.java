import java.util.Scanner;
class ArrayReverse
{
    public static void main(String args[])
    {
        int[] arr= {70,84,56,17,89,22};
        for( int i=arr.length-1;i>=0;i--)
        {
            System.out.print(arr[i] + " ");
        }
    }
}
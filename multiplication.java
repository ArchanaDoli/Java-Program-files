import java.util.Scanner;
class Multiplication
{
    public static void main(String args[])
    {
        Scanner sc=new Scanner(System.in);
        System.out.print("Enter a number to print multiplication table : ");
        int number=sc.nextInt();
        System.out.println("\nMultiplication table for" +number+":");
        for(int i=1;i<=10;i++)
        {
        System.out.printf(" %d*%d = %d\n ",number,i,(number*i));
        }
    }
}
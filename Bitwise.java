class Bitwise
{
    public static void main(String args[])
    {
        int a=3, b=7;
        System.out.println(a^b);
        System.out.println(a|b);
        System.out.println(a&b);
        int x=12,y=5;
        System.out.println("Before swap x is:"+x+" and y is: "+y+"");
        x=x+y;
        y=x-y;
        x=x-y;
        System.out.println("After swap x is:"+x+" and y is: "+y+"");
    }
}
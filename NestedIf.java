import java.util.Scanner;
class NestedIf
{
    public static void main(String args[])
    {
        Scanner sc = new Scanner(System.in);
        float cgpa=sc.nextFloat();
        if(cgpa>=7.5f)
        {
            int back=sc.nextInt();
            if(back<=2)
            {
                int coding=sc.nextInt();
                if(coding>=2)
                {
                    int comm=sc.nextInt();
                    if(comm>=60)
                    {
                        System.out.println("Eligible for placements");
                    }
                    else{
                        System.out.println("Improve your communication skills");
                    }
                }
                else{
                    System.out.println("Sorry you need to clear atleast 2 coding questions ");
                }
            }
            else{
                System.out.println("not eligible becoz only 1 backlog is allowed for placements");
            }
        }
        else{
            System.out.println("Not Eligible for placements");
        }
    }
}
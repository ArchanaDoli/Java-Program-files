class MathProblems
{
    public static void main(String args[])
    {
        int[][] math = {{10,20,30},{40,50,60},{70,80,90}};
        /*for(int i=0;i<3;i++)
        {
            for(int j=0;j<3;j++)
            {                                               //for printing in matrix form
                System.out.print(math[i][j] + "  ");
            }
            System.out.println();
        }*/

        /*for(int i=0;i<3;i++)
        {
            for(int j=0;j<3;j++)
            {
                System.out.print(math[j][i] + "  ");               // for printing in i in j and j in i form
            }
            System.out.println();
        }*/
       /*for(int i=0;i<3;i++)
        {
            int sum=0;
            for(int j=0;j<3;j++)                    //for printing sum of rows
            {
                sum+=math[i][j];
            }
            System.out.println(sum);
        }*/
        /*for(int i=0;i<3;i++)
        {
            int sum=0;
            for(int j=0;j<3;j++)
            {
                sum+=math[j][i];                    //for printing sum of columns
            }
            System.out.println(sum);
        }*/
       int rsum=0,lsum=0;
       for(int i=0;i<3;i++)
       {
        for(int j=0;j<3;j++)
        {
            if(i+j==math.length-1)
            {
                rsum+=math[i][j];
            }                                                      //for printing the sum of diagonals in matrix
        }
       }
       for(int i=0;i<3;i++)
       {
        for(int j=0;j<3;j++)
        {
            if(i==j)
            {
                lsum+=math[i][j];
            }
        }
       }
       System.out.println(lsum+rsum);    

    }
}
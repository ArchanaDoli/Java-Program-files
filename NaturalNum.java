class NaturalNum{
    public static int nat(int k)
    {
        if(k==0){
            return k;
        }
        else{
            return k+nat(k-1);
        }

    }
    public static void main(String[] args)
    {
        System.out.print(nat(7));
    }
}
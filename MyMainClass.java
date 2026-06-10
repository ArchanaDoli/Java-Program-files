abstract class Bank{

    //abstract method
    abstract public void loan(int perc);

    //non-abstract method
    public void netBanking()
    {
        System.out.println("yes net banking service available");
    }

}
class HDFC extends Bank{
    public void loan(int perc)
    {
        System.out.println("HDFC gives loan on " +perc+ " available " );
    }

}
class SBI extends Bank{
    public void loan(int perc)
    {
        System.out.println("SBI gives loan on " +perc+ " available" );
    }
}
class MyMainClass
{
    public static void main(String args[]){
        HDFC hobj=new HDFC();
        hobj.loan(12);

        SBI sobj=new SBI();
        sobj.loan(13);
        sobj.netBanking();

    }
}

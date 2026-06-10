class ATMDetails
{
   
        String card_type="debit";
        private static int pin=7075;
        int card_no=123456;
        int amount=10000;

        public void setPin(int newpin){
            this.pin=newpin;
            System.out.println("Pin changed Successfully");
        }
        
        public int getPin(){
            return this.pin;
        }
}
class ATM{
     public static void main(String args[])
    {    
        ATMDetails sbi=new ATMDetails();

        System.out.println("My pin is : "+sbi.getPin());

        sbi.setPin(1010);
        System.out.println(sbi.getPin());
    }
}

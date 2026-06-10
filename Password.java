class Password{
    public static void main(String args[])
    {
        String s="Bits8924";
        int len=s.length();
        boolean uppercase=false;
        boolean lowercase=false;
        boolean digit=false;
        boolean special=false;

        if(s.length()>=8)
        {   
        for(int i=0;i<s.length();i++){

            char ch= s.charAt(i);

        if(Character.isUpperCase(ch)){
            uppercase=true;
        }
        else if(Character.isLowerCase(ch)){
            lowercase=true;
        }
        else if(Character.isDigit(ch)){
            digit=true;
        }
        else{
            special=true;
        }
        
        }
        if(uppercase&&lowercase&&digit&&special){
            System.out.println("valid password");
        }
        else{
             System.out.println("Invalid password");
        }
        }
    }
}

class GetAsciiValue{
    public static void main(String args[])
    {
        /*char c='z';
        System.out.println(c-96);*/

        /*String s= "bits";

        char[] ch=s.toCharArray();                  

        for(char c:ch){
              System.out.println(c+"->"+(c-96));
        }*/
      
       /*char ch='a';
       System.out.println((int)ch);*/                   //ASCII values

       String s="a1s2c5d8";
       int sum=0;              

        for(int i=0;i<s.length();i++){

            if(s.charAt(i) >= '0' && s.charAt(i) <= '9')
            {
                sum+=(int)s.charAt(i)-'0';
            }
        }  
        System.out.println(sum); 
    }        
}
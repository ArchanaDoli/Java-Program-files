interface Animal{
    public void eat();
    public void sound();
}
class Cat implements Animal{
    public void eat()
    {
        System.out.println("cats eats fish..");
    }
    public void sound()
    {
        System.out.println("cats sounds as Meowww!..");
    }
}
class InterfaceExample{
    public static void main(String args[]){
        Cat cobj=new Cat();
        cobj.eat();
        cobj.sound(); 
    }
}
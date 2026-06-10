class Employee{
    int id=6624;
    static String name="Archana";
    float salary=120000.34f;
    String email="doliarchana0@gmail.com";
    String role="Data Analyst";

    public static void display(){
       System.out.println("Name is :"+name);
    }
}
class EmpData{
    public static void main(String args[])
    {
        Employee e=new Employee();
        System.out.println(e.name);
        e.display();

    }
}
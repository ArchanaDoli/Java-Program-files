
class Employee1
{
    int id;
    String name;
    int salary;
    String email;
    String role;
    static String company="google";

    public Employee1(int id,String name,int salary,String email,String role)
    {
        this.id=id;
        this.name=name;
        this.salary=salary;
        this.email=email;
        this.role=role;
       
    }
    public void displayDetails() 
    {
        System.out.println("Id is : "+this.id);
        System.out.println("Name is : "+this.name);
        System.out.println("Salary is : "+this.salary);
        System.out.println("Email is : "+this.email);
        System.out.println("Role is : "+this.role);
        System.out.println("Company is : "+Employee1.company);
        System.out.println("-----------------------------");
    }
}    
    public class EmpData1{
        public static void main(String args[]) {
            Employee1 e1=new Employee1(6624,"Archna",90000,"doliarchna0@gmail.com","Data Analyst");
            Employee1 e2=new Employee1(6649,"Appu",10000,"appu1@gmail.com","System Engineer");
            e1.displayDetails();
            e2.displayDetails();
        }


    }



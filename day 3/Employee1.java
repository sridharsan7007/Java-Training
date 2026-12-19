// class Employee{
//     int id;
//     String name;
//     double salary;
//     int age;

//     // default constructor or non-parameterized
//     public Employee(){
//         System.out.println("Employee object is created");

//     }
//     Employee(int i,String n,double s,int a)
//     {
//         id=i;
//         name=n;
//         salary=s;
//         age=a;

//     }
//     public void display()
//     {
//     System.out.println("Name :"+name);
//     System.out.println("Age :"+age);
//     System.out.println("ID :"+id);
//     System.out.println("Salary :"+salary);
//     }
    

// }
// class constructor{
//     public static void main(String[] args){
//         Employee e1=new Employee();
//         Employee e2=new Employee(107,"arun",50000,19);
//         e2.display();
//     }
// }









class Employee1{
    int id;
    String name;
    double salary;
    int age;

    // default constructor or non-parameterized
    public Employee1(){
        System.out.println("Employee object is created");

    }
    Employee1(int id,String name,double salary,int age)
    {
        this.id=id;
        this.name=name;
        this.salary=salary;
        this.age=age;

    }
    public void display()
    {
    System.out.println("Name :"+name);
    System.out.println("Age :"+age);
    System.out.println("ID :"+id);
    System.out.println("Salary :"+salary);
    }
    

}
class constructor{
    public static void main(String[] args){
        Employee1 e1=new Employee1();
        Employee1 e2=new Employee1(107,"arun",5000988,19);
        e2.display();
    }
}
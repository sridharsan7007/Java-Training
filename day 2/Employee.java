class Employee{
    int id;
    String email;
    String name;
    String address;
    int phone;
    String dept;

    boolean islogin(boolean ans)
    {
            return ans;
        
    }

     void printDetails()
    {
        System.out.println("ID :"+id);
        System.out.println("E-mail:"+email);
        System.out.println("Name:"+name);
        System.out.println("Address :"+address);
        System.out.println("Phone No :"+phone);
        System.out.println("Dept:"+dept);
    }
    

}

class ClassNObject{
    public static void main(String[] args)
    {
       Employee e1=new Employee();

        e1.id =1;
        e1.email="john@gmail.com";
        e1.name="john";
        e1.address = "tamilnadu";
        e1.phone=963852147;
        e1.dept   ="CSE";


        System.out.println("Login:"+e1.islogin(true));
        e1.printDetails();
    }
}
class Employee2{
    int id;
    String name;
    double salary;
    int age;


void display(){
    System.out.println("ID:"+id);
    System.out.println("Name :"+name);
    System.out.println("Salary :"+salary);
    System.out.println("Age :"+age);
}
}
// types of inheritance
// single - one parent -one child
// multilevel grandparent -parent -grandchild
// multiple -two parent having same child
// hierarcial - one parent having multiple child
// hybrid - combination of multiple and multilevel
class SDE extends Employee2{
    

}

class Sales extends Employee2{

}

class Marketing extends Employee2{

}
class Inheritance{
    public static void main(String[] args){
        SDE s1 = new SDE();
        s1.id=101;
        s1.name="John";
        s1.salary=50000;
        s1.age=21;
        s1.display();

        Sales sl1= new Sales();
        sl1.id=102;
        sl1.name="Smith";
        sl1.salary=55000;
        sl1.age=20;
        sl1.display();

    }

}


//1. class dtudent having name ,rollno,age ,cgpa
// create a parameterized constructor to initialize call attribute
// create a methods display deatils to print inforamation
// create a three students objects with diffrent details
// //2... create a class bank account with private attribute acc no,acc holder
// // and balance
// make all sttribute private
// create setter and getter for those attribute 
// create a method deposit having parameter amount 
// and withdraw having same acc
// withdraw should not be ALLOWED IS BALANCE IS SUFFICENT AND BAALance should not be negative

// 3..create a parent class vehicle having attribute brand ans speed also method
// start display inforamtion

// create 2 child class vehicle one is car(* no of doors) 2 is bike(has gear)
// use inheritance and parameterized constructor and dispaly
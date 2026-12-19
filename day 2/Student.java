class Student{
    int id;
    String name;
    float cgpa;
    char grade;
    String dept;

    // behaviour
    boolean isAttendingClass(boolean ans)
    {
            return ans;
        
    }
    void displayDetails()
    {
        System.out.println("ID :"+id);
        System.out.println("Name :"+name);
        System.out.println("CGPA :"+cgpa);
        System.out.println("Grade :"+grade);
        System.out.println("Department :"+dept);

    }

}


class ClassNObject{

    // class and object
    // class is blue print of object
    // class is basically repersenting some world entity
    // having property and behaviour
    // example student
    // class Student having property like name,rollno,age and 
    // behaviour is like action such as study,play,sleep
    // doing assignment etc.,,
    // class is like general template (form)and it will be follow by class object
    // object is instance of class following all the rules of class
    // there can be multiple object of same class 
    // and object can access the property and behaviour of class
    // each object having their own memory

    public static void main(String[] args)
    {
        // syntax 
        // classname objectname = new classname();
        Student s1= new Student();
        s1.id =1;
        s1.name="John";
        s1.cgpa=9.5f;
        s1.grade = 'A';
        s1.dept   ="CSE";

        System.out.println("Attending Class :"+s1.isAttendingClass(true));
        s1.displayDetails();
    }

    // create a class having name Employee
    // Main class name having name employee
    // properties -id,email,name,address,phone,dept
    // bheaviour -printDetails(),islogin()
}
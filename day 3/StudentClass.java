
class Student {
    String name;
    int rollNo;
    int age;
    double cgpa;

    // Parameterized constructor
    Student(String name, int rollNo, int age, double cgpa) {
        this.name = name;
        this.rollNo = rollNo;
        this.age = age;
        this.cgpa = cgpa;
    }

    // Display method
    void displayDetails() {
        System.out.println("Name: " + name);
        System.out.println("Roll No: " + rollNo);
        System.out.println("Age: " + age);
        System.out.println("CGPA: " + cgpa);
        System.out.println("----------------");
    }

    public static void main(String[] args) {

        Student s1 = new Student("Arun", 101, 19, 8.5);
        Student s2 = new Student("Bala", 102, 20, 9.0);
        Student s3 = new Student("Kumar", 103, 19, 8.7);

        s1.displayDetails();
        s2.displayDetails();
        s3.displayDetails();
    }
}

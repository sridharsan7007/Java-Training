class MethodOverloading{

    //method overloading is mechanisms by which we can create multiple methods with the same name but different parameters or different types of parameters
    static void add(int a, int b)
    {
        System.out.println("Sum :"+(a+b));
    }
    static void add(int a, float b)
    {
        System.out.println("Sum :"+(a+b));
    }
    public static void main(String[] args){

        add(5, 5);
        add(10, 10.5f);
    }
}




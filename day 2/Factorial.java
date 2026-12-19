import java.util.Scanner;
class FactorialPattern{

    static void Factorial(int n)
    {
         int fact =1;
        for(int i =1 ;i<= n;i++){
            fact = fact * i;
        }
        System.out.print("Factorial is :"+fact);
    }

    public static void main(String[] args){
        Scanner sc= new Scanner(System.in);
        System.out.println("Enter a n :");
        int n = sc.nextInt();

        Factorial(n);

    } 
    
}
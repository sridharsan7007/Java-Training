// import java.util.Scanner;
// class Recursion{
// we use void when we don't want to return anything from the function
//     static void count(int n){
        
//             if(n==0)return;
                
            
//             System.out.print(n+" ");
//             count(n-1);
        


//     }


//     public static void main(String[] args){
//         Scanner sc= new Scanner(System.in);
//         System.out.println("Enter a number :");
//          int n = sc.nextInt();
//          count(n);

//          sc.close();
//     }

import java.util.Scanner;
class Factorial{
    // here we use int because we want to return the value of factorial
    static int Fact(int n){
        
        if(n == 0|| n ==1 ) return 1;
        
        return n * Fact(n-1);
    }

    public static void main(String[] args){
        Scanner sc= new Scanner(System.in);
       System.out.println("Enter a number :");

        int n = sc.nextInt();

        Fact(n);
        System.err.println(Fact(n));
    }
}
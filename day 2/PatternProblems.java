// // import java.util.Scanner;

// // class PatternProblem{

// //     static void squarePattern(int n)
// //     {
// //         for(int i =1; i<=n; i++){
// //             for(int j =1; j<= n; j++){
// //                 System.out.print("* ");
// //             }
// //             System.out.println();
// //         }
// //     }

// //     public static void main(String[] args){
// //         Scanner sc= new Scanner(System.in);
// //         System.out.println("Enter a number :");
// //         int n = sc.nextInt();

// //         squarePattern(n);
// //     }
// // }
// // // print rectangle where each rows or element represent row number
// // 

// import java.util.Scanner;

// class PatternProblem{

//     static void rectanglePattern(int m,int n){
//         int count =1;
//         for(int i =1; i<=m; i++){
//             for(int j =1; j<= n; j++){
//                 System.out.print(count++ +" ");
//             }
//             System.out.println();
//         }
//     }
//     public static void main(String[] args){
//         Scanner sc= new Scanner(System.in);
//         System.out.println("Enter a m :");
//         int m = sc.nextInt();
//         System.out.println("Enter a n :");
//         int n = sc.nextInt();

//         rectanglePattern(m,n);

//         sc.close();
// }       




// }
import java.util.Scanner;
class PatternProblem{

    static void Pattern(int n,int m)
        
    
    {
        for(int i =1; i<=n; i++){
            for(int j =1; j<= m;j++ )
            {
                if(i == 1 || i == n || j == 1 || j == m)
                {
                    System.out.print("*");
                }
                else
                {
                    System.out.print(" ");
                }
            }
           
            System.out.println();
        }
    }
     public static void main(String[] args){
        Scanner sc= new Scanner(System.in);
        System.out.println("Enter a n :");
        int n = sc.nextInt();
        System.out.println("Enter a m:");
        int m = sc.nextInt();

        Pattern(n,m);
     

}
}

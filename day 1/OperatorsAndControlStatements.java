import java.util.Scanner;

class OperatorsAndControlStatements{
    
    public static void main(String[] agrs){
         Scanner sc = new Scanner(System.in);

        // System.out.println("Enter Age :");
        // int age = sc.nextInt();

        // if(age<18)

        // {
        //     System.out.println("Users cannot vote");

        // }
        // else
        // {
        //     System.out.println("Users can vote");
        // }

        // String day = "Sunday";

        // if(day =="Friday")
        // {
        //     System.out.println("It is First weekend");
        // }
        // else if(day == "Saturday")
        // {
        //     System.out.println("Second weekend");
        // }
        // else if(day == "Sunday")
        // {
        //     System.out.println("Luffy dayyyyyy");
        // }
        // else
        // {
        //     System.out.println("Working Day");
        // }

    //     int age = 25;
    //     boolean is_citizen = false;

    //     if(age >=18)
    //     {
    //     if(is_citizen)
    //     {
    //         System.out.println("User can vote");
    //     }
    //     else
    //     {
    //         System.out.println("Age is vaild but user is not citizen");
    //     }
    // }
    // else
    // {
    //     System.out.println("User cannot vote");
    // }

    //while loop
    // int i =0;
    // while(i <=10)
    // {
    //     System.out.println(i+" ");
    //     i++;
    // }
    // do while loop
    // int i = 11;
    // do {
    //      System.out.println(i+" ");
    //       i++;
    // } while(i <=10);

    //for loop
    // for(int i  =0; i <= 10; i++)
    // {
    //     System.out.println(i+" ");
    // }

    //break
    // for(int i =0; i<=10; i++)
    // {
    //      System.out.println(i+" ");

    //      if(i==5)
    //      {
    //         break;
    //      }
    // }System.out.println();

    //continue
    // for(int i =0; i<=10; i++)
    // {
    //      System.out.println(i+" ");

    //      if(i == 5)
    //      {
    //         continue;
    //      }
    // }System.out.println();

    // AND =&&
    // OR = ||
    // NOT = !
    // int age = 17;
    // boolean driving_liencence=true;

    // if(age >=18 && driving_liencence == true)
    // {
    //     System.out.println("User can drive");
    // }
    // else
    // {
    //     System.out.println("User cannot drive");
    // }

    // OR LOOP
    int age = 19;
    boolean driving_liencence=true;

    if(age >=18 || driving_liencence == true)
    {
        System.out.println("User can drive");
    }
    else
    {
        System.out.println("User cannot drive");
    }
    }
}

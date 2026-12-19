import java.util.Scanner;

class SwitchCase{
    public static void main(String[] agrs)
    // switch case statement
    {   
        Scanner sc=new Scanner(System.in);
        System.out.print("Enter a day :");
        String day=sc.next();

        switch(day){
            case "Monday":
                System.out.println("Working day 1");
                break;

            case "Tuesday":
                System.out.println("Working day 2");
                break;

            case "Wednesday":
                System.out.println("Working day 3");
                break;

            case "Thursday":
                System.out.println("Working day 4");
                break;

            case "Friday":
                System.out.println("First weekend");
                break;

            case "Saturday":
                System.out.println("Second weekend");
                break;

            case "Sunday":
                System.out.println("Holiday");
                break;

            default:
                System.out.println("Invalid day");
                break;

        }
        
    }
    
}
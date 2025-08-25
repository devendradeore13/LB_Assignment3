import java.util.*;
class BonusProblem {
    public static void main(String[] args){
        Scanner sc = new Scanner(System.in);
        int choice;
        do {
            System.out.println("1. Grade Evaluation");
            System.out.println("2. Leap Year Check");
            System.out.println("3. Day of the Week");
            System.out.println("4. Default Values of Variables");
            System.out.println("5. Exit");
            choice = sc.nextInt();
            switch(choice){
                case 1:
                    int marks = sc.nextInt();
                    if(marks>=90) System.out.println("Grade A");
                    else if(marks>=75) System.out.println("Grade B");
                    else if(marks>=50) System.out.println("Grade C");
                    else System.out.println("Fail");
                    break;
                case 2:
                    int year = sc.nextInt();
                    if((year%4==0 && year%100!=0) || year%400==0)
                        System.out.println("Leap Year");
                    else
                        System.out.println("Not Leap Year");
                    break;
                case 3:
                    int day = sc.nextInt();
                    switch(day){
                        case 1: System.out.println("Monday"); break;
                        case 2: System.out.println("Tuesday"); break;
                        case 3: System.out.println("Wednesday"); break;
                        case 4: System.out.println("Thursday"); break;
                        case 5: System.out.println("Friday"); break;
                        case 6: System.out.println("Saturday"); break;
                        case 7: System.out.println("Sunday"); break;
                        default: System.out.println("Invalid");
                    }
                    break;
                case 4:
                    System.out.println("Default int = 0, double = 0.0, boolean = false, Object = null");
                    break;
                case 5:
                    System.out.println("Exiting...");
                    break;
                default: System.out.println("Invalid choice");
            }
        } while(choice!=5);
    }
}

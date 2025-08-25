import java.util.*;
class Problem4 {
    static void askForPositiveNumber(){
        Scanner sc = new Scanner(System.in);
        int n;
        do {
            n = sc.nextInt();
        } while(n<=0);
        System.out.println("You entered a positive number: "+n);
    }
    public static void main(String[] args){
        askForPositiveNumber();
    }
}

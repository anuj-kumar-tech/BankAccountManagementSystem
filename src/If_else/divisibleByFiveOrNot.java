package If_else;
import java.util.Scanner;
public class divisibleByFiveOrNot {
    public static void main(String [] Args){
        Scanner an = new Scanner(System.in);
        System.out.print("Enter positive number : ");
        int n = an.nextInt();
        if(n % 5 == 0) System.out.println("The number " + n + " is divisible by 5");
        else System.out.println("The number " + n + " is not divisible by 5");
    }
}

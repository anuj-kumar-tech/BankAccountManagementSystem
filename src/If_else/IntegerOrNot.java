package If_else;
import java.util.Scanner;
public class IntegerOrNot {
    public static void main(String [] Args){
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter a number : ");
        double n = sc.nextDouble();
         // 1st method
        if(n % 1 == 0)
        {
            System.out.println("The number is Integer");
        }
        else
        {
            System.out.println("The number is not a Integer");
        }

        //2nd method
        if(n == (int) n)
        {
            System.out.println("The number is Integer");
        }
        else
        {
            System.out.println("The number is not a Integer");
        }


        //3rd method
        int x = (int) n;
        if(n-x > 0)
        {
            System.out.println("The number is not an Integer");
        }
        else
        {
            System.out.println("The number is an Integer");
        }
    }
}

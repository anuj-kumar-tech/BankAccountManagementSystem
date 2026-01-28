package If_else;
import java.util.Scanner;
public class ProfitLoss {
    public static void main(String [] Args)
    {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter CP : ");
        double CP = sc.nextInt();
        System.out.print("Enter SP : ");
        double SP = sc.nextInt();

        if(SP > CP)
        {
            System.out.println("Profit is : " + (SP-CP));
            System.out.printf("Profit Percentage is : %.2f", ((SP-CP)/CP * 100));
        }
        if(SP == CP)
        {
            System.out.println("No Profit No Loss");
        }
        if(SP < CP)
        {
            System.out.println("Loss : " + (CP-SP));
            System.out.printf("Loss Percentage is : %.2f",  ((CP-SP)/CP * 100));
        }
    }
}

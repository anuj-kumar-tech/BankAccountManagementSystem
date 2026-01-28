package If_else;
import java.util.Scanner;
public class AbsoluteValue {
    public static void main(String [] Args){
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter a value : ");
        int n = sc.nextInt();
        // this is 1st method
//        if(n >= 0)
//        {
//            System.out.println(n);
//        }
//        else
//        {
//            System.out.println(-n);
//        }

        // this is 2nd method
        if(n < 0)  n = -n;
        System.out.println(n);

    }
}

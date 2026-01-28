package If_else;
import java.util.Scanner;
public class oddEvan {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter Number : ");
        int n = sc.nextInt();
        if(n % 2 == 0){
            System.out.println("The number " + n + " is even");
        }
        else
        {
            System.out.println("The number " + n + " is not even");
        }
    }
}

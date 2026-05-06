import java.util.Scanner;

public class TokenRing
{
    public static void main(String args[])
    {
        Scanner sc = new Scanner(System.in);

        int n;

        System.out.println("Enter number of processes:");
        n = sc.nextInt();

        int token = 0;

        for(int i = 0; i < n; i++)
        {
            System.out.println("Process P" + i + " created");
        }

        int choice;

        do
        {
            System.out.println("\nCurrent Token at P" + token);

            System.out.println(
            "Enter process number to access critical section:");

            int req = sc.nextInt();

            while(token != req)
            {
                System.out.println(
                "Token passed from P" + token +
                " to P" + ((token + 1) % n));

                token = (token + 1) % n;
            }

            System.out.println(
            "Process P" + req +
            " entered Critical Section");

            System.out.println(
            "Process P" + req +
            " exited Critical Section");

            System.out.println("Continue? 1.Yes 0.No");
            choice = sc.nextInt();

        } while(choice == 1);

        sc.close();
    }
}
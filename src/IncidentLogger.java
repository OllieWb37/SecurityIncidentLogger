import java.util.Scanner;

public class IncidentLogger
{
    public static void main(String[] args)
    {
        Scanner scanner = new Scanner(System.in);

        System.out.println("Security Incident Logger");

        scanner.close();
        String answer = "yes";

        while (answer.equals("yes"))
        {
            System.out.println();
            System.out.println("Select an option:");
            System.out.println();
            System.out.println("1. Log a new incident");
            System.out.println("2. View logged incidents");
            System.out.println("3. Exit");

            System.out.print("Enter your choice (1-3): ");
            int choice = scanner.nextInt();
            scanner.nextLine();

            while (choice < 1 || choice > 3)
            {
                System.out.println(choice + " is not a valid option. Please enter a number between 1 and 3.");
                System.out.print("Enter your choice (1-3): ");
                choice = scanner.nextInt();
                scanner.nextLine();
                
                scanner.close();
            }
        }
    }
}
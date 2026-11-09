import java.util.Scanner;

public class IncidentLogger
{
    public static void main(String[] args)
    {
        Scanner scanner = new Scanner(System.in);

        System.out.println("Security Incident Logger");

        String reply = "yes";

        while (reply.equals("yes"))
        {
            System.out.println("-----------------------");
            System.out.println("Select an option:");
            System.out.println();
            System.out.println("1. Log a new incident");
            System.out.println("2. View logged incidents");
            System.out.println("3. Search incidents");
            System.out.println("4. Exit");

            System.out.print("Enter your choice (1-4): ");
            
            while (!scanner.hasNextInt())
            {
                System.out.println("Invalid input. Please enter a number between 1 and 4.");
                scanner.nextLine();
                System.out.print("Enter choice: ");
            }
            
            
            scanner.nextLine();
            
            while (choice < 1 || choice > 4)
            {
                System.out.println(choice + " is not a valid option. Please enter a number between 1 and 4.");
                System.out.print("Enter your choice (1-4): ");
                choice = scanner.nextInt();
                scanner.nextLine();
            }

            if (choice == 1)
            {
                System.out.println("Add incident:");
            }
            else if (choice == 2)
            {
                System.out.println("View incidents:");
            }
            else if (choice == 3)
            {
                System.out.println("Search incidents:");
            }
            else if (choice == 4)
            {
                reply = "no";
            }

            if (choice != 4)
            {
                System.out.print("Return to the menu? ");
                reply = scanner.nextLine();

                while (!reply.equals("Yes") && !reply.equals("No"))
                {
                    System.out.print("Please enter 'Yes' or 'No' ");
                    reply = scanner.nextLine();
                }
            }
        }

        System.out.println("The program will now close.");
        scanner.close();
    }
}
import java.util.Scanner;

public class IncidentLogger
{
    public static void main(String[] args)
    {
        Scanner scanner = new Scanner(System.in);

        int[] incidentIds = new int[100];
        String[] incidentTypes = new String[100];
        String[] incidentSeverities = new String[100];
        String[] incidentDates = new String[100];
        String[] incidentStatuses = new String[100];
        int incidentCount = 0;

        System.out.println("Security Incident Logger");
        System.out.println("------------------------");
        System.out.println("Before the program can be accessed, you are required to provide some further details.");

        System.out.print("Please enter your full name: ");
        String fullName = scanner.nextLine();

        System.out.print("Where do you work? ");
        String companyName = scanner.nextLine();
        
        System.out.print("How many years have you worked for " + companyName + "? ");
        String yearsWorked = scanner.nextLine();
        
        System.out.println();
        System.out.println("You have been working at " + companyName + " for " + yearsWorked + " years. " + "The required information has been successfully gathered. Welcome to the program " + fullName + ".");
        
        String reply = "yes";

        while (reply.equalsIgnoreCase("yes"))
        {
            System.out.println();
            System.out.println("Please see below the menu options and select from the list:");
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
            
            int choice = scanner.nextInt();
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
                if (incidentCount < incidentTypes.length)
                {
                    addIncident(scanner, incidentIds, incidentTypes, incidentSeverities, incidentDates, incidentStatuses, incidentCount);
                    incidentCount++;
                }
                else
                {
                    System.out.println("Incident log is full.");
                }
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

private static void addIncident(Scanner scanner, int[] incidentIds, String[] incidentTypes, String[] incidentSeverities, String[] incidentDates, String[] incidentStatuses, int incidentCount)
{
        incidentIds[incidentCount] = incidentCount + 1;
        incidentTypes[incidentCount] = readInput(scanner, "Incident type: ");
        
        System.out.print("Severity (Low, Medium, High, Critical): ");
        incidentSeverities[incidentCount] = scanner.nextLine();
        
        while (!incidentSeverities[incidentCount].equalsIgnoreCase("Low") &&
        !incidentSeverities[incidentCount].equalsIgnoreCase("Medium") &&
        !incidentSeverities[incidentCount].equalsIgnoreCase("High") &&
        !incidentSeverities[incidentCount].equalsIgnoreCase("Critical"))
    {
        System.out.println("Invalid input. Please enter Low, Medium, High, or Critical.");
        System.out.print("Severity (Low, Medium, High, Critical): ");
        incidentSeverities[incidentCount] = scanner.nextLine();
    }

    incidentDates[incidentCount] = readInput(scanner, "Date (YYYY-MM-DD): ");

    incidentStatuses[incidentCount] = readInput(scanner, "Status: ");

    System.out.println("Incident successfully logged with ID: " + incidentIds[incidentCount] + ".");
}

private static String readInput(Scanner scanner, String prompt)
{
    System.out.print(prompt);
    String input = scanner.nextLine();

    while (input.length() == 0)
    {
        System.out.print("This cannot be left blank. Please enter a value: " + prompt);
        input = scanner.nextLine();
    }
    
    return input;
}
}





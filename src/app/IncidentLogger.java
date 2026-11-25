package app;

import java.util.Scanner;

public class IncidentLogger
{
    public static void main(String[] args)
    {
        Scanner scanner = new Scanner(System.in);

        int[] incidentIds = new int[5];
        String[] incidentTypes = new String[5];
        String[] incidentSeverities = new String[5];
        String[] incidentDates = new String[5];
        String[] incidentStatuses = new String[5];
        int incidentCount = 0;

        System.out.println("Security Incident Logger");
        System.out.println("------------------------");
        System.out.println("Before the program can be accessed, you are required to provide some further details.");

        System.out.println();
        System.out.print("Please enter your full name: ");
        String fullName = scanner.nextLine();

        System.out.print("Where do you work? ");
        String companyName = scanner.nextLine();
        
        System.out.print("How many years have you worked for " + companyName + "? ");
        
        int yearsWorked = scanner.nextInt();
        scanner.nextLine();

        String yearWord = "years";
        if (yearsWorked == 1)
        {
            yearWord = "year";
        }
        
        System.out.println();
        System.out.println("You have been working at " + companyName + " for " + yearsWorked + " " + yearWord + ". " + "User information has been successfully verified. Welcome to the program " + fullName + ".");
        
        String reply = "yes";

        while (reply.equals("yes") || reply.equals("Yes"))
        {
            System.out.println();
            System.out.println("Please see below the menu options and select from the list:");
            System.out.println();
            System.out.println("1. Log a new incident");
            System.out.println("2. View logged incidents");
            System.out.println("3. Search incidents");
            System.out.println("4. Exit");

            System.out.println();
            System.out.print("Enter your choice (1-4): ");
            String choice = scanner.nextLine();
            
            while (!choice.equals("1") && !choice.equals("2") && !choice.equals("3") && !choice.equals("4"))
            {
                System.out.println("Invalid input. Please enter a number between 1 and 4.");
                System.out.print("Enter choice: ");
                choice = scanner.nextLine();
            }
            
            if (choice.equals("1"))
            {
                if (incidentCount < incidentTypes.length)
                {
                    addIncident(scanner, incidentIds, incidentTypes, incidentSeverities, incidentDates, incidentStatuses, incidentCount);
                    incidentCount++;
                }
                else
                {
                    System.out.println();
                    System.out.println("Incident log is full. No more incidents can be logged.");
                }
            }
            else if (choice.equals("2"))
            {
                displayIncidents(incidentIds, incidentTypes, incidentSeverities, incidentDates, incidentStatuses, incidentCount);
            }
            else if (choice.equals("3"))
            {
                searchByType(scanner, incidentIds, incidentTypes, incidentSeverities, incidentDates, incidentStatuses, incidentCount);
            }
            else if (choice.equals("4"))
            {
                reply = "no";
            }
            if (!choice.equals("4"))
            {
                System.out.print("Return to the menu? ");
                reply = scanner.nextLine();

                while (!reply.equals("Yes") && !reply.equals("No") && !reply.equals("yes") && !reply.equals("no"))
                {
                    System.out.print("Please enter 'Yes' or 'No' ");
                    reply = scanner.nextLine();
                }
            }
        }

        System.out.println("User successfully logged out. Thank you for using the Security Incident Logger.");
        scanner.close();
    }
    
    private static void addIncident(Scanner scanner, int[] incidentIds, String[] incidentTypes, String[] incidentSeverities, String[] incidentDates, String[] incidentStatuses, int incidentCount)
    {
        incidentIds[incidentCount] = incidentCount + 1;
        incidentTypes[incidentCount] = readInput(scanner, "Incident type: ");
        
        System.out.print("Severity (Low, Medium, High, Critical): ");
        incidentSeverities[incidentCount] = scanner.nextLine();
        
        while (!incidentSeverities[incidentCount].equals("Low") && !incidentSeverities[incidentCount].equals("low") &&!incidentSeverities[incidentCount].equals("Medium") && !incidentSeverities[incidentCount].equals("medium") && !incidentSeverities[incidentCount].equals("High") && !incidentSeverities[incidentCount].equals("high") &&!incidentSeverities[incidentCount].equals("Critical") && !incidentSeverities[incidentCount].equals("critical"))
    {
        System.out.println("Invalid input. Please enter Low, Medium, High, or Critical.");
        System.out.print("Severity (Low, Medium, High, Critical): ");
        incidentSeverities[incidentCount] = scanner.nextLine();
    }

    incidentDates[incidentCount] = readInput(scanner, "Date (YYYY-MM-DD): ");

    incidentStatuses[incidentCount] = readInput(scanner, "Status: ");

    System.out.println("Incident successfully logged with ID: " + incidentIds[incidentCount] + ".");
}
private static void displayIncidents(int[] incidentIds, String[] incidentTypes, String[] incidentSeverities, String[] incidentDates, String[] incidentStatuses, int incidentCount)
{
    if (incidentCount == 0)
    {
        System.out.println("No incidents have been logged.");
    }
    else
    {
        System.out.println();
        System.out.println("Logged Incidents:");
        
        for (int i = 0; i < incidentCount; i++)
        {
            displayOneIncident(incidentIds, incidentTypes, incidentSeverities, incidentDates, incidentStatuses, i);
        }
    }
}

private static void displayOneIncident(int[] incidentIds, String[] incidentTypes, String[] incidentSeverities, String[] incidentDates, String[] incidentStatuses, int i)
{
            System.out.println("-----------------");
            System.out.println("ID: " + incidentIds[i]);
            System.out.println();
            System.out.println(" | Type: " + incidentTypes[i]);
            System.out.println(" | Severity: " + incidentSeverities[i]);
            System.out.println(" | Date: " + incidentDates[i]);
            System.out.println(" | Status: " + incidentStatuses[i]);

            if (incidentSeverities[i].equals("Critical") || incidentSeverities[i].equals("critical"))
            {
                System.out.println(" | CRITICAL PRIORITY: This incident is marked as Critical. Immediate attention is required.");
            }

            System.out.println();
        }

        private static void searchByType(Scanner scanner, int[] incidentIds, String[] incidentTypes, String[] incidentSeverities, String[] incidentDates, String[] incidentStatuses, int incidentCount)
        {
            if (incidentCount == 0)
            {
                System.out.println("No incidents have been logged.");
            }
            else
            {
                String searchType = readInput(scanner, "Enter an incident type to search for: ");
                boolean found = false;
                
                for (int i = 0; i < incidentCount; i++)
                    {
                        if (incidentTypes[i].toLowerCase().equals(searchType.toLowerCase()))
                            {
                                displayOneIncident(incidentIds, incidentTypes, incidentSeverities, incidentDates, incidentStatuses, i);
                                found = true;
                            }
                    }
                    if (!found)
                        {
                            System.out.println("No incidents found with the type: " + searchType);
                        }
            }
        }

private static String readInput(Scanner scanner, String prompt)
{
    System.out.print(prompt);
    String input = scanner.nextLine();

    while (input.length() == 0)
    {
        System.out.print("This cannot be left blank. Please enter a value: " );
        input = scanner.nextLine();
    }
    
    return input;
}
}





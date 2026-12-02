package app;

import java.util.Scanner;
import model.Incident;

public class IncidentLogger
{
    public static void main(String[] args)
    {
        Scanner scanner = new Scanner(System.in);

        Incident[] incidents = new Incident[5];
        int incidentCount = 0;

        System.out.println("Security Incident Logger");
        System.out.println("------------------------");
        System.out.println("Before the program can be accessed, you are required to provide some further details.");

        System.out.println();
        System.out.print("Please enter your full name: ");
        String fullName = scanner.nextLine();

        System.out.print("Where do you work? ");
        String companyName = scanner.nextLine();
        
        String yearsQuestion = "How many years have you worked for " + companyName + "? ";

        int yearsWorked = readInteger(scanner, yearsQuestion);
        
        while (yearsWorked < 0)
        {
            System.out.println("Years worked cannot be negative.");
            yearsWorked = readInteger(scanner, yearsQuestion);
        }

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
                if (incidentCount < incidents.length)
                {
                    addIncident(scanner, incidents, incidentCount);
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
                displayIncidents(incidents, incidentCount);
            }
            else if (choice.equals("3"))
            {
                searchByType(scanner, incidents, incidentCount);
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

    private static int readInteger(Scanner scanner, String question)
    {
        System.out.print(question);

        while (!scanner.hasNextInt())
        {
            String invalidInput = scanner.nextLine();

            System.out.println("'" + invalidInput + "' is not a valid input. Please enter a whole number.");
            System.out.print(question);
        }

        int number = scanner.nextInt();
        scanner.nextLine();
        return number;
    }
    
    private static void addIncident(Scanner scanner, Incident[] incidents, int incidentCount)
    {
        int id = incidentCount + 1;
        String type = readInput(scanner, "Incident type: ");
        
        System.out.print("Severity (Low, Medium, High, Critical): ");
        String severity = scanner.nextLine();
        
        while (!severity.equals("Low") && !severity.equals("low") &&!severity.equals("Medium") && !severity.equals("medium") && !severity.equals("High") && !severity.equals("high") &&!severity.equals("Critical") && !severity.equals("critical"))
    {
        System.out.println("Invalid input. Please enter Low, Medium, High, or Critical.");
        System.out.print("Severity (Low, Medium, High, Critical): ");
        severity = scanner.nextLine();
    }

    String date = readInput(scanner, "Date (YYYY-MM-DD): ");
    String status = readInput(scanner, "Status: ");

    incidents[incidentCount] = new Incident(id, type, severity, date, status);

    System.out.println("Incident successfully logged with ID: " + id + ".");
}
private static void displayIncidents(Incident[] incidents,int incidentCount)
{
    if (incidentCount == 0)
    {
        System.out.println("No incidents have been logged.");
    }
    else
    {
        System.out.println();
        System.out.println("Logged Incidents:");
        System.out.println("-----------------");
        
        for (int i = 0; i < incidentCount; i++)
        {
            displayOneIncident(incidents[i]);
        }
    }
}

private static void displayOneIncident(Incident incident)
{
            System.out.println(incident);
         
            if (incident.isCritical())
            {
                System.out.println(" | CRITICAL PRIORITY: This incident is marked as Critical. Immediate attention is required.");
            }

            System.out.println();
        }

        private static void searchByType(Scanner scanner, Incident[] incidents,int incidentCount)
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
                        if (incidents[i].getType().toLowerCase().equals(searchType.toLowerCase()))
                            {
                                displayOneIncident(incidents[i]);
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





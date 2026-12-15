package app;

import java.util.Scanner;
import model.Incident;
import model.CriticalIncident;

public class IncidentLogger
{
    public static void main(String[] args)
    {
        Scanner scanner = new Scanner(System.in);
        IncidentManager incidentManager = new IncidentManager();

        System.out.println("Security Incident Logger");
        System.out.println("------------------------");
        System.out.println("Before the program can be accessed, you are required to provide some further details.");

        System.out.println();
        String fullName = readInput(scanner, "Please enter your full name: ");

        String companyName = readInput(scanner, "Where do you work? ");
        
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
        System.out.println("User information has been successfully verified. "+ fullName + " has been working at "+ companyName + " for " + yearsWorked + " " + yearWord + ". " + "Authentication passed." + " " + "Welcome to the program " + fullName + ".");
        
        String reply = "yes";

        while (reply.equals("yes") || reply.equals("Yes"))
        {
            System.out.println();
            System.out.println("Please see below the menu options and select from the list:");
            System.out.println();
            System.out.println("1. Log a new incident");
            System.out.println("2. View logged incidents");
            System.out.println("3. Search incidents by type");
            System.out.println("4. Update incident status");
            System.out.println("5. Save incidents to file");
            System.out.println("6. Exit");

            System.out.println();
            System.out.print("Enter your choice (1-6): ");
            String choice = scanner.nextLine();
            
            while (!choice.equals("1") && !choice.equals("2") && !choice.equals("3") && !choice.equals("4") && !choice.equals("5") && !choice.equals("6"))
            {
                System.out.println("Invalid input. Please enter a number between 1 and 6.");
                System.out.print("Enter choice: ");
                choice = scanner.nextLine();
            }
            
            if (choice.equals("1"))
            {
                addIncident(scanner, incidentManager);
            }
            else if (choice.equals("2"))
            {
                incidentManager.displayAllIncidents();
            }
            else if (choice.equals("3"))
            {
                searchByType(scanner, incidentManager);
            }
            else if (choice.equals("4"))
            {
                updateIncidentStatus(scanner, incidentManager);
            }

            else if (choice.equals("5"))
            {
                incidentManager.saveIncidentsToFile();
            }

            else if (choice.equals("6"))
            {
                reply = "no";
            }
            
            if (!choice.equals("6"))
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

    private static void addIncident(Scanner scanner, IncidentManager incidentManager)
    {
        if (incidentManager.isFull())    
        {
        System.out.println("Incident log is full. No more incidents can be logged.");
        }
        else
        {
            int id = incidentManager.getNextIncidentID();
            String type = readInput(scanner, "Incident type: ");
        
            System.out.print("Severity (Low, Medium, High, Critical): ");
            String severity = scanner.nextLine();
        
            while (!severity.equals("Low") && !severity.equals("low") &&!severity.equals("Medium") && !severity.equals("medium") && !severity.equals("High") && !severity.equals("high") &&!severity.equals("Critical") && !severity.equals("critical"))
            {
                System.out.println("Invalid input. Please enter Low, Medium, High, or Critical.");
                System.out.print("Severity (Low, Medium, High, Critical): ");
                severity = scanner.nextLine();
            }
            
            String date = readInput(scanner, "Date: ");
            String status = readStatus(scanner);
            
            Incident incident;
            
            if (severity.equals("Critical") || severity.equals("critical"))
            {
                incident = new CriticalIncident(id, type, severity, date, status);
            }
            else
            {
                incident = new Incident(id, type, severity, date, status);
            }

            if (incidentManager.addIncident(incident))
            {
                System.out.println("Incident successfully logged with ID: " + id + ".");
            }
            else
            {
                System.out.println("Incident log is full. No more incidents can be logged.");
            }
        }
    }

    private static void searchByType(Scanner scanner, IncidentManager incidentManager)
    {
        if (incidentManager.getIncidentCount() == 0)
        {
            System.out.println("No incidents have been logged.");
        }
        else
        {
            String searchType = readInput(scanner, "Enter an incident type to search for: ");
            System.out.println();

            incidentManager.searchByType(searchType);
        }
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

    private static String readInput(Scanner scanner, String prompt)
    {
        System.out.print(prompt);
        String input = scanner.nextLine();

        while (input.trim().length() == 0)
        {
            System.out.print("This cannot be left blank. Please enter a value: ");
            input = scanner.nextLine();
        }

        return input.trim();
    }

    private static void updateIncidentStatus(Scanner scanner, IncidentManager incidentManager)
    {
        if (incidentManager.getIncidentCount() == 0)
        {
            System.out.println("No incidents have been logged.");
        }
        else
        {
            int id = readInteger(scanner, "Enter the ID of the incident to update: ");
            
            if (!incidentManager.incidentExists(id))
            {
                System.out.println("Incident ID " + id + " not found.");
            }
            else
            {
                String status = readStatus(scanner);

                if (incidentManager.updateIncidentStatus(id, status))
                {
                    System.out.println("Incident ID " + id + " status updated to: " + status);
                } 
            }
        }
    }
    
    private static String readStatus(Scanner scanner)
    {
        System.out.print("Status (Open, Pending, Closed): ");
        String status = scanner.nextLine();

        while (!status.equals("Open") && !status.equals("open") && !status.equals("Pending") && !status.equals("pending") && !status.equals("Closed") && !status.equals("closed"))
        {
            System.out.println("Invalid input. Please enter Open, Pending, or Closed.");
            System.out.print("Status (Open, Pending, Closed): ");
            status = scanner.nextLine();
        }
        
        return status;
    }
}
    

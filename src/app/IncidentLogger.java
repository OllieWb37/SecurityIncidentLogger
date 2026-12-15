package app;

import java.util.Scanner;
import model.Incident;
import model.CriticalIncident;

// IncidentLogger handles the console interaction: greeting the user, collecting input, displaying the menu and calling the manager or model.
// IncidentManager handles the stored incidents, keeping menu input separate from incident storage and searching.

public class IncidentLogger
{

    // main() collects the user's details first, then repeats the menu until the user exits.
    // Each menu option is handled by its own method so main() stays readable.
    
    public static void main(String[] args)
    {
        Scanner scanner = new Scanner(System.in);
        IncidentManager incidentManager = new IncidentManager();

        System.out.println("Security Incident Logger");
        System.out.println("------------------------");
        System.out.println("Before the program can be accessed, you are required to provide some further details.");

        // readInput() is reused so required text fields use the same blank input checks rather than each prompt implementing them separately.

        System.out.println();
        String fullName = readInput(scanner, "Please enter your full name: ");
        String companyName = readInput(scanner, "Where do you work? ");

        // Keeping the prompt in a variable allows readInteger() to repeat the same question if the entry is not a whole number.

        String yearsQuestion = "How many years have you worked for " + companyName + "? ";

        int yearsWorked = readInteger(scanner, yearsQuestion);

        // This separate check repeats the input until it is zero or greater. A negative numeric value is invalid.
        
        while (yearsWorked < 0)
        {
            System.out.println("Years worked cannot be negative.");
            yearsWorked = readInteger(scanner, yearsQuestion);
        }

        // The singular/plural choice keeps the welcome message grammatically correct for one year while using the same output statement.

        String yearWord = "years";
        if (yearsWorked == 1)
        {
            yearWord = "year";
        }
        
        System.out.println();
        System.out.println("User information has been successfully verified. "+ fullName + " has been working at "+ companyName + " for " + yearsWorked + " " + yearWord + ". " + "Authentication passed." + " " + "Welcome to the program " + fullName + ".");

        // The reply determines whether the menu runs again.
        // The menu continues for a 'yes' response and stops when the user chooses exit or answers 'no'.
        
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

            // The loop repeats until one of the six valid options is entered, so the if/else chain below never has to handle unexpected input.
            
            while (!choice.equals("1") && !choice.equals("2") && !choice.equals("3") && !choice.equals("4") && !choice.equals("5") && !choice.equals("6"))
            {
                System.out.println("Invalid input. Please enter a number between 1 and 6.");
                System.out.print("Enter choice: ");
                choice = scanner.nextLine();
            }

            // Each validated menu choice calls the method or manager operation responsible for that task.
            // This keeps the menu's selection logic separate from the task implementation.
            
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

            // Exit skips the return question because the user has already asked to leave.
            // Other options ask whether to repeat the menu and validate the response before the loop condition uses it.
            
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

    // This method checks capacity before asking for incident details, so the user is not prompted for information that cannot be stored.
    // The method creates a CriticalIncident for critical severity, so both incident types can then be passed to IncidentManager through the shared Incident type.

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

            // Only the listed severity spellings are accepted.
            // Validating here stops any other spelling reaching those comparisons and being treated as non-critical by mistake.
        
            while (!severity.equals("Low") && !severity.equals("low") &&!severity.equals("Medium") && !severity.equals("medium") && !severity.equals("High") && !severity.equals("high") &&!severity.equals("Critical") && !severity.equals("critical"))
            {
                System.out.println("Invalid input. Please enter Low, Medium, High, or Critical.");
                System.out.print("Severity (Low, Medium, High, Critical): ");
                severity = scanner.nextLine();
            }
            
            String date = readInput(scanner, "Date: ");
            String status = readStatus(scanner);

            // The variable uses the parent type Incident so it can refer to either a regular Incident or CriticalIncident.
            // The object created here determines its priority message behaviour.
            
            Incident incident;
            
            if (severity.equals("Critical") || severity.equals("critical"))
            {
                incident = new CriticalIncident(id, type, severity, date, status);
            }
            else
            {
                incident = new Incident(id, type, severity, date, status);
            }

            // The manager confirms whether incident storage was successful.
            // This check keeps the success message tied to an actual successful add.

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

    // Searching is not attempted when the manager is empty.
    // readInput() ensures the search term is not blank before the manager checks the stored incident types.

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

    // This check confirms the next entry is a whole number before it is read.
    // If it isn't, nextLine() removes that entry so the user can try again.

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

        // nextInt() leaves the newline from the Enter key in the input.
        // Reading it here stops the next nextLine() call from returning an empty string.

        scanner.nextLine();

        return number;
    }

    // This shared input method rejects empty answers for required text fields.
    // Trimming the returned value also removes spaces at either end.
    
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

    // The ID is checked before asking for a new status.
    // This avoids prompting for a value that cannot be applied when the requested incident does not exist.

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

                // incidentExists() has already confirmed the ID, so this update should always succeed.
                // The check is kept so the success message is only shown when the update actually happened.

                if (incidentManager.updateIncidentStatus(id, status))
                {
                    System.out.println("Incident ID " + id + " status updated to: " + status);
                } 
            }
        }
    }

    // Restricting status values to the options used by the program keeps status checks consistent.
    // This includes the active and closed incident rules used elsewhere.
    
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
    

package app;

import java.io.FileWriter;
import java.io.IOException;
import model.Incident;

// IncidentManager owns the incident collection and the operations performed on it.
// Keeping these responsibilities here means IncidentLogger can focus on the menu and input, while Incident stores the details of one incident.

public class IncidentManager 
{

    // The array can store up to five incidents. incidentCount tracks how many incidents have been added, so the manager processes only those records.

    private Incident[] incidents = new Incident[5];
    private int incidentCount = 0;

    public int getIncidentCount()
    {
        return incidentCount;
    }

    // IDs are assigned in order as incidents are added.
    // Since the count is increased after each successful add, count + 1 is the next available ID.

    public int getNextIncidentID()
    {
        return incidentCount + 1;
    }

    // This method checks whether all array spaces are in use, giving the manager and menu one consistent way to check if more incidents can be added.

    public boolean isFull()
    {
        return incidentCount == incidents.length;
    }

    // The capacity check must happen before using incidentCount as an array index.
    // If the array is full, the method reports failure and leaves both the array and count unchanged.

    public boolean addIncident(Incident incident)
    {
        if (isFull())
        {
            return false;
        }

        incidents[incidentCount] = incident;
        incidentCount++;

        return true;
    }

    // Active critical incidents are shown first so urgent incidents are seen before non-critical incidents.
    // Only the display order changes. The array keeps the order the incidents were added.

    public void displayAllIncidents()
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

            // This loop checks every stored incident and displays active critical incidents first.
            // The stored array remains in the order incidents were added, only the display order is changed.

            for (int i = 0; i < incidentCount; i++)
            {
                if (incidents[i].isCritical() && (incidents[i].getStatus().equals("Open") || incidents[i].getStatus().equals("open") || incidents[i].getStatus().equals("Pending") || incidents[i].getStatus().equals("pending")))
                {
                    displayOneIncident(incidents[i]);
                }
            }

            // Display the incidents not shown by the previous loop, so each appears once.

            for (int i = 0; i < incidentCount; i++)
            {
                if (!(incidents[i].isCritical() && (incidents[i].getStatus().equals("Open") || incidents[i].getStatus().equals("open") || incidents[i].getStatus().equals("Pending") || incidents[i].getStatus().equals("pending"))))
                {
                    displayOneIncident(incidents[i]);
                }
            }
        }
    }

    // Both sides are converted to lower case so a search for 'phishing' still matches 'Phishing'.
    // The method prints the matches itself and also returns whether any were found.

    public boolean searchByType(String searchType)
    {
        if (incidentCount == 0)
        {
            System.out.println("No incidents have been logged.");
            return false;
        }
        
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

        return found;
    }

    // Displaying one incident in a shared method avoids repeating the same output steps in displayAllIncidents() and searchByType().
    // The priority message comes from the incident object, so a CriticalIncident can provide its own message while the manager handles both types.

    private void displayOneIncident(Incident incident)
    {

        System.out.println(incident);

        String priorityMessage = incident.getPriorityMessage();
        
        if (!priorityMessage.equals(""))
        {
            System.out.println(priorityMessage);
        }

        System.out.println();
    }

    // The loop checks each stored incident until its ID matches.
    // The method returns true when it updates a matching incident.
    // The method returns false when no incident has the given ID.

    public boolean updateIncidentStatus(int id, String newStatus)
    {
        for (int i = 0; i < incidentCount; i++)
        {
            if (incidents[i].getID() == id)
            {
                incidents[i].setStatus(newStatus);
                return true;
            }
        }
        return false;
    }

    // This lets the logger check whether an ID exists before asking for a replacement status.

    public boolean incidentExists(int id)
    {
        for (int i = 0; i < incidentCount; i++)
        {
            if (incidents[i].getID() == id)
            {
                return true;
            }
        }
        return false;
    }

    public void saveIncidentsToFile()
    {
        if (incidentCount == 0)
        {
            System.out.println("No incidents have been logged.");
            return;
        }
        
        // The writer is declared outside the try block so the finally block can still reach it and close it if an error happens.
        // Opening it this way replaces the previous file contents on each save.

    FileWriter writer = null;

    try
    {
        writer = new FileWriter("incidents.txt");

        // This loop writes active critical incidents first without changing the order of the incidents in the array.

        for (int i = 0; i < incidentCount; i++)
        {
            if (incidents[i].isCritical() && (incidents[i].getStatus().equals("Open") || incidents[i].getStatus().equals("open") || incidents[i].getStatus().equals("Pending") || incidents[i].getStatus().equals("pending")))
            {
                writeIncidentToFile(writer, incidents[i]);
            }
        }

        // This writes every incident not already written above, including critical closed incidents.
        // These loops export each stored incident to the file once.

        for (int i = 0; i < incidentCount; i++)
        {
            if (!(incidents[i].isCritical() && (incidents[i].getStatus().equals("Open") || incidents[i].getStatus().equals("open") || incidents[i].getStatus().equals("Pending") || incidents[i].getStatus().equals("pending"))))
            {
                writeIncidentToFile(writer, incidents[i]);
            }
        }

        // Setting writer to null after a successful close tells the finally block there is nothing left to close, so the file is never closed twice.

        writer.close();
        writer = null;

        System.out.println("Incidents successfully saved to incidents.txt");
    }

    catch (IOException e)
    {
        System.out.println("There was a problem saving the incident(s) to the text file.");
    }
   
    finally
    {

        // The writer is closed after a failure as well as after a successful save.

        if (writer != null)
        {
            try
            {
                writer.close();
            }
            catch (IOException e)
            {
                System.out.println("There was a problem closing the file.");
            }
        }
    }
}

// IOException is declared rather than caught here so saveIncidentsToFile handles every file error in one place.

    private void writeIncidentToFile(FileWriter writer, Incident incident) throws IOException
    {
        writer.write(incident.toString());
        String priorityMessage = incident.getPriorityMessage();
        
        if (!priorityMessage.equals(""))
        {
            writer.write(" | ");
            writer.write(priorityMessage);
        }
        
        writer.write(System.lineSeparator());
    }
}

    

        
    


 
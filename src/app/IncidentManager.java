package app;

import java.io.FileWriter;
import java.io.IOException;
import model.Incident;

public class IncidentManager 
{
    private Incident[] incidents = new Incident[5];
    private int incidentCount = 0;

    public int getIncidentCount()
    {
        return incidentCount;
    }

    public int getNextIncidentID()
    {
        return incidentCount + 1;
    }

    public boolean isFull()
    {
        return incidentCount == incidents.length;
    }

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

            for (int i = 0; i < incidentCount; i++)
            {
                if (incidents[i].isCritical() && (incidents[i].getStatus().equals("Open") || incidents[i].getStatus().equals("open") || incidents[i].getStatus().equals("Pending") || incidents[i].getStatus().equals("pending")))
                {
                    displayOneIncident(incidents[i]);
                }
            }

            for (int i = 0; i < incidentCount; i++)
            {
                if (!(incidents[i].isCritical() && (incidents[i].getStatus().equals("Open") || incidents[i].getStatus().equals("open") || incidents[i].getStatus().equals("Pending") || incidents[i].getStatus().equals("pending"))))
                {
                    displayOneIncident(incidents[i]);
                }
            }
        }
    }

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
    
    FileWriter writer = null;

    try
    {
        writer = new FileWriter("incidents.txt");

        for (int i = 0; i < incidentCount; i++)
        {
            if (incidents[i].isCritical() && (incidents[i].getStatus().equals("Open") || incidents[i].getStatus().equals("open") || incidents[i].getStatus().equals("Pending") || incidents[i].getStatus().equals("pending")))
            {
                writeIncidentToFile(writer, incidents[i]);
            }
        }

        for (int i = 0; i < incidentCount; i++)
        {
            if (!(incidents[i].isCritical() && (incidents[i].getStatus().equals("Open") || incidents[i].getStatus().equals("open") || incidents[i].getStatus().equals("Pending") || incidents[i].getStatus().equals("pending"))))
            {
                writeIncidentToFile(writer, incidents[i]);
            }
        }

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

    

        
    


 
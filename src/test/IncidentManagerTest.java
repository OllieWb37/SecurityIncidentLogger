package test;

import app.IncidentManager;
import model.CriticalIncident;
import model.Incident;

public class IncidentManagerTest 
{
    static int passed = 0;
    static int failed = 0;

    static void check(String description, boolean condition)
    {
        if (condition)
        {
            passed++;
            System.out.println("PASSED: " + description);
        }
        else
        {
            failed++;
            System.out.println("FAILED: " + description);
        }
    }

    static void incidentManagerAddsIncident()
    {
        IncidentManager manager = new IncidentManager();
        Incident incident = new Incident(1, "Data breach", "High", "2026-04-12", "Open");

        check("IncidentManager adds an incident successfully", manager.addIncident(incident));
        check("Incident count is updated correctly after adding an incident", manager.getIncidentCount() == 1);
        check ("Next incident ID increases correctly after adding an incident", manager.getNextIncidentID() == 2);
    }

    static void incidentManagerSearchesByType()
    {
        IncidentManager manager = new IncidentManager();
        manager.addIncident(new Incident(1, "Data breach", "High", "2026-04-12", "Open"));

        check("Search by type returns true for existing type", manager.searchByType("Data breach"));
        check("Search by type returns false for non-existing type", !manager.searchByType("Malware"));
        check("Search by type ignores capitalisation", manager.searchByType("DATA BREACH"));
    }

    static void incidentManagerRejectsIncidentWhenFull()
    {
        IncidentManager manager = new IncidentManager();
        
        for (int i = 1; i <= 5; i++)
        {
            manager.addIncident(new Incident(i, "Phishing", "Low", "2026-11-25", "Open"));
        }

        check("IncidentManager is full after adding 5 incidents", manager.isFull());
        check("Incident count reaches five after adding five incidents", manager.getIncidentCount() == 5);

        Incident sixthIncident = new Incident(6, "Ransomware", "Medium", "2024-10-09", "Closed");

        check("IncidentManager does not add a sixth incident when full", !manager.addIncident(sixthIncident));
        check ("Incident count remains 5 after attempting to add a sixth incident", manager.getIncidentCount() == 5);
    }

    static void priorityMessageIsReturnedForCriticalIncident()
    {
        Incident regularIncident = new Incident(1, "Phishing", "Low", "2025-07-02", "Closed");

        Incident criticalIncident = new CriticalIncident(2, "Malware", "Critical", "2026-12-08", "Open");

        criticalIncident.setStatus("Closed");
        check("Closed critical incident returns no priority message", criticalIncident.getPriorityMessage().equals(""));
        
        criticalIncident.setStatus("closed");
        check("Lowercase closed critical incident returns no priority message", criticalIncident.getPriorityMessage().equals(""));
        
        criticalIncident.setStatus("Open");
        check("Open critical incident returns no priority message", criticalIncident.getPriorityMessage().equals("CRITICAL PRIORITY: This incident is marked as Critical. Immediate attention is required."));

        criticalIncident.setStatus("open");
        check("Lowercase open critical incident returns no priority message", criticalIncident.getPriorityMessage().equals("CRITICAL PRIORITY: This incident is marked as Critical. Immediate attention is required."));

        check("Regular incident returns non-critical message", regularIncident.getPriorityMessage().equals(""));
        check("Critical incident returns critical message", criticalIncident.getPriorityMessage().equals("CRITICAL PRIORITY: This incident is marked as Critical. Immediate attention is required."));
    }

    static void incidentManagerStartsEmpty()
    {
        IncidentManager manager = new IncidentManager();

        check ("IncidentManager starts with zero incidents", manager.getIncidentCount() == 0);
        check ("IncidentManager is not full when empty", !manager.isFull());
        check ("Next incident ID will be 1", manager.getNextIncidentID() == 1);
    }

    static void incidentManagerUpdatesStatus()
    {
        IncidentManager manager = new IncidentManager();
        Incident incident = new Incident(1, "Data breach", "High", "2026-09-12", "Open");

        manager.addIncident(incident);

        check("Incident status updates for an existing ID", manager.updateIncidentStatus(1, "Closed"));
        check("Updated status is stored", incident.getStatus().equals("Closed"));
        check("Incident status does not update for a non-existing ID", !manager.updateIncidentStatus(99, "Closed"));
    }

    public static void main(String[] args)
    {
        incidentManagerAddsIncident();
        incidentManagerSearchesByType();
        incidentManagerRejectsIncidentWhenFull();
        priorityMessageIsReturnedForCriticalIncident();
        incidentManagerStartsEmpty();
        incidentManagerUpdatesStatus();
        
        System.out.println();
        System.out.println(passed + " tests passed, " + failed + " tests failed");
    }
}




package test;

import app.IncidentManager;
import model.CriticalIncident;
import model.Incident;

// This class checks the incident manager and incident classes without needing to enter data through the program's menu.
// Each test creates its own manager or incidents so the results do not depend on records left over from another test.
// No testing framework is used, so the tests are plain static methods that report through a shared check() method.
// These tests cover adding, searching, capacity limits, priority messages and status updates.

public class IncidentManagerTest 
{

    // These counters summarise the results from all checks.
    // They are static so every test method adds to the same totals, which lets main() print one final summary.

    static int passed = 0;
    static int failed = 0;

    // A shared check method keeps the result-counting and output consistent.
    // Each test gives it a description and a condition that should be true.
    // Keeping this logic in one place means a change to the output format only has to be made once.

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

    // These checks verify that adding one incident changes the manager's stored count and next ID as expected.
    // A fresh manager makes the expected starting values predictable.
    // The next ID is checked as well as the count because the logger uses it to assign IDs to new incidents.

    static void incidentManagerAddsIncident()
    {
        IncidentManager manager = new IncidentManager();
        Incident incident = new Incident(1, "Data breach", "High", "2026-04-12", "Open");

        check("IncidentManager adds an incident successfully", manager.addIncident(incident));
        check("Incident count is updated correctly after adding an incident", manager.getIncidentCount() == 1);
        check ("Next incident ID increases correctly after adding an incident", manager.getNextIncidentID() == 2);
    }

    // Search checks cover a matching type, a type with no match, and a match written with different capitalisation.
    // This verifies both the result returned by searchByType() and its case-insensitive comparison.
    // The no match case is tested separately because a method that always returned true would pass the first check alone.

    static void incidentManagerSearchesByType()
    {
        IncidentManager manager = new IncidentManager();
        manager.addIncident(new Incident(1, "Data breach", "High", "2026-04-12", "Open"));

        check("Search by type returns true for existing type", manager.searchByType("Data breach"));
        check("Search by type returns false for non-existing type", !manager.searchByType("Malware"));
        check("Search by type ignores capitalisation", manager.searchByType("DATA BREACH"));
    }

    // The manager has a capacity of five incidents. Filling it first allows this test to check the boundary case.
    // A sixth incident is rejected and the count remains at 5.
    // The sixth incident deliberately uses a different type, severity and status from the first five, so it cannot be mistaken for one of them.
    // Checking the count afterwards proves the rejected incident was not stored.
    // Without that check, addIncident() could return false but still overwrite or add data.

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

    // The critical incident is stored in an Incident variable.
    // This checks that calls to getPriorityMessage() use the behaviour of the actual object, including how its status affects the message.
    // A regular incident is included to show that the base class returns no priority message, so only critical incidents that are still open or pending trigger an alert.
    // Both capitalisations of "open" and "closed" are tested because the logger accepts either form of status input.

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

    // These checks establish the manager's starting boundary conditions: it contains no incidents, is not full and will assign 'ID: 1' next.

    static void incidentManagerStartsEmpty()
    {
        IncidentManager manager = new IncidentManager();

        check ("IncidentManager starts with zero incidents", manager.getIncidentCount() == 0);
        check ("IncidentManager is not full when empty", !manager.isFull());
        check ("Next incident ID will be 1", manager.getNextIncidentID() == 1);
    }

    // This checks both the update result and the incident object itself.
    // The unknown ID check verifies that the manager reports failure when there is no matching incident to change.

    static void incidentManagerUpdatesStatus()
    {
        IncidentManager manager = new IncidentManager();
        Incident incident = new Incident(1, "Data breach", "High", "2026-09-12", "Open");

        manager.addIncident(incident);

        check("Incident status updates for an existing ID", manager.updateIncidentStatus(1, "Closed"));
        check("Updated status is stored", incident.getStatus().equals("Closed"));
        check("Incident status does not update for a non-existing ID", !manager.updateIncidentStatus(99, "Closed"));
    }

    // Calling each test method here runs the full set and then reports the combined pass/fail totals.
    // The totals are printed last so the overall result is visible without reading every individual line.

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




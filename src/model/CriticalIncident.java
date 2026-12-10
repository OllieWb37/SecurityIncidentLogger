package model;

// This class represents a Critical Incident, a specialised type of Incident.
// Keeping it as a subclass allows the manager to store critical and regular incidents together in the same incident array. 
// Shared incident information stays in Incident, while the critical-specific behaviour is encapsulated in CriticalIncident.

public class CriticalIncident extends Incident
{
    // Incident defines the shared fields and methods for all incidents, including id, type, severity, date, and status as well as common methods such as the getters.
    // Extending Incident allows this class to reuse them instead of declaring the shared fields again.
    // Passing the values to super(...) calls the Incident constructor to initialise those fields for this CriticalIncident.

    public CriticalIncident(int id, String type, String severity, String date, String status)
    {
        super(id, type, severity, date, status);
    }

    // This method has the same signature as Incident.getPriorityMessage().
    // It overrides the method in the parent class to provide a specific message for critical incidents.
    // This keeps critical response behaviour within the CriticalIncident class, while still allowing the IncidentManager to call getPriorityMessage() through an incident reference and treat all incidents uniformly.
    
    public String getPriorityMessage()
    {

        // A closed critical incident stays in the logger, but does not require an urgent alert.
        // The status input accepts "Closed" and "closed".

        if (getStatus().equals("Closed") || getStatus().equals("closed"))
        {
            return "";
        }
        else
        {
            
            // Open and pending critical incidents still require an urgent response.
            // IncidentManager can call this method through an incident reference, so the critical specific response stays in this subclass.

        return "CRITICAL PRIORITY: This incident is marked as Critical. Immediate attention is required.";
        }
    }
}

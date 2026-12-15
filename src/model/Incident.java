package model;

// Incident holds the information shared by every incident in the logger.
// Keeping these fields in one parent class lets regular and critical incidents use the same structure and be stored together in an incident array.

public class Incident 
{
    
    // Private fields keep incident details inside this class.
    // Other classes access the values through getters, while status updates are made through setStatus().

    private int id;
    private String type;
    private String severity;
    private String date;
    private String status;

    // The constructor receives all details when an incident is created.
    // Each incident object starts with a complete set of information.

    public Incident (int id, String type, String severity, String date, String status)
    {
        this.id = id;
        this.type = type;
        this.severity = severity;
        this.date = date;
        this.status = status;
    }

    // These getters let other classes read private incident details without giving them direct access to change those fields.

    public int getID()
    {
        return id;
    }

    public String getType()
    {
        return type;
    }

    public String getSeverity()
    {
        return severity;
    }

    public String getDate()
    {
        return date;
    }

    public String getStatus()
    {
        return status;
    }

    // This creates one consistent text representation of an incident.
    // The logger can print or save the object using the same formatting.

    public String toString()
    {
        return "ID: " + id +  " - " + "Type: " + type + " | Severity: " + severity + " | Date: " + date + " | Status: " + status;
    }
    
    // Checks the severity to decide whether the incident counts as critical.
    
    public boolean isCritical()
    {
        return severity.equals("Critical") || severity.equals("critical");
    }

    // Regular incidents have no priority alert, so this returns an empty string.
    // CriticalIncident overrides this method to return an alert, so the manager can call it on either type of incident.

    public String getPriorityMessage()
    {
        return "";
    }

    // The logger can change an incident's status after it has been added.
    // This setter updates the status while keeping the incident's other details.

    public void setStatus(String status)
    {
        this.status = status;
    }
}
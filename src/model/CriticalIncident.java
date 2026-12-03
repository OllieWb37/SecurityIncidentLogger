package model;

public class CriticalIncident extends Incident
{
    public CriticalIncident(int id, String type, String severity, String date, String status)
    {
        super(id, type, severity, date, status);
    }

    public String getPriorityMessage()
    {
        return "CRITICAL PRIORITY: This incident is marked as Critical. Immediate attention is required.";
    }
}

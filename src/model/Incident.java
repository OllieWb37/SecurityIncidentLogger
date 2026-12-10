package model;

public class Incident 
{
    private int id;
    private String type;
    private String severity;
    private String date;
    private String status;

    public Incident (int id, String type, String severity, String date, String status)
    {
        this.id = id;
        this.type = type;
        this.severity = severity;
        this.date = date;
        this.status = status;
    }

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

    public String toString()
    {
        return "ID: " + id +  " - " + "Type: " + type + " | Severity: " + severity + " | Date: " + date + " | Status: " + status;
    }

    public boolean isCritical()
    {
        return severity.equals("Critical") || severity.equals("critical");
    }

    public String getPriorityMessage()
    {
        return "";
    }

    public void setStatus(String status)
    {
        this.status = status;
    }
}
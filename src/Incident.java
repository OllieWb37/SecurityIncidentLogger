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

    public String toString()
    {
        return "ID: " + id + " | Type: " + type + " | Severity: " + severity + " | Date: " + date + " | Status: " + status;
    }
}

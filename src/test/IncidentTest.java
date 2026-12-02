package test;

import model.Incident;

public class IncidentTest 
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

    static void constructorStoresInputCorrectly()
    {
        Incident incident = new Incident(1, "Data breach", "Critical", "2026-11-25", "Open");
        
        check("ID is stored correctly", incident.getID() == 1);
        check("Type is stored correctly", incident.getType().equals("Data breach"));
        check("Severity is stored correctly", incident.getSeverity().equals("Critical"));
        check("Date is stored correctly", incident.getDate().equals("2026-11-25"));
        check("Status is stored correctly", incident.getStatus().equals("Open"));
    }

    static void toStringShowsIncidentDetails()
    {
        Incident incident = new Incident(1, "Data breach", "Critical", "2026-11-25", "Open");

        String expectedString = "ID: 1 - Type: Data breach | Severity: Critical | Date: 2026-11-25 | Status: Open";

        check("toString shows all the incident details correctly", incident.toString().equals(expectedString));
    }

    static void criticalSeverityIsIdentifiedCorrectly()
    {
        Incident capitalCritical = new Incident(1, "Data breach", "Critical", "2026-11-25", "Open");
        Incident lowercaseCritical = new Incident(2, "Data breach", "critical", "2026-11-25", "Open");
        Incident highSeverity = new Incident(3, "Phishing", "High", "2026-11-27", "Open");

        check("Capital 'Critical' is identified as critical", capitalCritical.isCritical());
        check("Lowercase 'critical' is identified as critical", lowercaseCritical.isCritical());
        check("Non-critical severity is not identified as critical", !highSeverity.isCritical());
    }
    public static void main(String[] args)
    {
        constructorStoresInputCorrectly();
        toStringShowsIncidentDetails();
        criticalSeverityIsIdentifiedCorrectly();

        System.out.println();
        System.out.println(passed + " tests passed, " + failed + " tests failed");
    }
}


  

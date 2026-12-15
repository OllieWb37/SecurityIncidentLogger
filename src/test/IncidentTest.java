package test;

import model.Incident;

// This class checks that Incident stores and reports its details correctly.
// These tests focus on the Incident class itself, so they can be run without entering data through the logger's menu.

public class IncidentTest 
{
    // These are static so that all the static test methods add to the same totals.
    // This lets main() report one summary for the whole run.

    static int passed = 0;
    static int failed = 0;

    // This shared method avoids repeating the same pass/fail output logic in every test.
    // Each test supplies a description and the condition that should be true.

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

    // This test creates an Incident with known values and checks each getter.
    // It verifies that the constructor places every supplied value into the correct field.

    static void constructorStoresInputCorrectly()
    {
        Incident incident = new Incident(1, "Data breach", "Critical", "2026-11-25", "Open");
        
        check("ID is stored correctly", incident.getID() == 1);
        check("Type is stored correctly", incident.getType().equals("Data breach"));
        check("Severity is stored correctly", incident.getSeverity().equals("Critical"));
        check("Date is stored correctly", incident.getDate().equals("2026-11-25"));
        check("Status is stored correctly", incident.getStatus().equals("Open"));
    }

    // This test compares the complete text returned by toString() with the expected format.
    // Checking the whole string also catches missing fields.

    static void toStringShowsIncidentDetails()
    {
        Incident incident = new Incident(1, "Data breach", "Critical", "2026-11-25", "Open");

        String expectedString = "ID: 1 - Type: Data breach | Severity: Critical | Date: 2026-11-25 | Status: Open";

        check("toString shows all the incident details correctly", incident.toString().equals(expectedString));
    }

    // These checks cover both capitalisations currently accepted by Incident.isCritical(), and confirm that a different severity is not incorrectly treated as critical.
    // "High" is included because a method that always returns true would pass the first two checks.

    static void criticalSeverityIsIdentifiedCorrectly()
    {
        Incident capitalCritical = new Incident(1, "Data breach", "Critical", "2026-11-25", "Open");
        Incident lowercaseCritical = new Incident(2, "Data breach", "critical", "2026-11-25", "Open");
        Incident highSeverity = new Incident(3, "Phishing", "High", "2026-11-27", "Open");

        check("Capital 'Critical' is identified as critical", capitalCritical.isCritical());
        check("Lowercase 'critical' is identified as critical", lowercaseCritical.isCritical());
        check("Non-critical severity is not identified as critical", !highSeverity.isCritical());
    }

    // Each test group is called explicitly. 
    // All test methods are added here to ensure the test program will run.
    // The totals are printed last so the overall result is visible without reading every individual line.
    public static void main(String[] args)
    {
        constructorStoresInputCorrectly();
        toStringShowsIncidentDetails();
        criticalSeverityIsIdentifiedCorrectly();

        System.out.println();
        System.out.println(passed + " tests passed, " + failed + " tests failed");
    }
}


  
